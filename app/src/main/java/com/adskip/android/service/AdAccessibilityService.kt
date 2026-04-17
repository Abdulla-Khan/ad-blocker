package com.adskip.android.service

import android.accessibilityservice.AccessibilityService
import android.os.Handler
import android.os.Looper
import android.util.Log
import android.view.accessibility.AccessibilityNodeInfo
import android.view.accessibility.AccessibilityEvent
import com.adskip.android.data.BlockType
import com.adskip.android.data.EventLogger
import com.adskip.android.engine.RuleEngine
import dagger.hilt.android.AndroidEntryPoint
import javax.inject.Inject

@AndroidEntryPoint
class AdAccessibilityService : AccessibilityService() {
    @Inject
    lateinit var ruleEngine: RuleEngine

    @Inject
    lateinit var eventLogger: EventLogger

    private val adActivityClasses = setOf(
        "com.google.android.gms.ads.AdActivity",
        "com.google.android.gms.ads.OutOfContextTestingActivity",
        "com.google.android.gms.ads.VideoActivity",
        "com.google.ads.AdActivity",
        "com.google.android.gms.ads.internal.overlay.OverlayController"
    )

    private val closeButtonKeywords = listOf(
        "close", "skip", "dismiss", "x", "done", "cancel"
    )

    private var currentAdPackage: String? = null
    private val handler = Handler(Looper.getMainLooper())
    private var retryRunnable: Runnable? = null

    override fun onAccessibilityEvent(event: AccessibilityEvent?) {
        if (event == null) return

        when (event.eventType) {
            AccessibilityEvent.TYPE_WINDOW_STATE_CHANGED -> handleWindowChange(event)
            AccessibilityEvent.TYPE_WINDOW_CONTENT_CHANGED -> {
                if (currentAdPackage != null) {
                    tryDismissCurrentAd()
                }
            }
        }
    }

    private fun handleWindowChange(event: AccessibilityEvent) {
        val className = event.className?.toString() ?: return
        val packageName = event.packageName?.toString() ?: return

        if (isAdActivity(className, packageName)) {
            currentAdPackage = packageName
            eventLogger.logBlocked(packageName, BlockType.INTERSTITIAL)
            Log.i(TAG, "Detected ad activity: $className")
            dismissAdWithRetry()
        } else if (currentAdPackage != null) {
            currentAdPackage = null
            cancelRetry()
        }
    }

    private fun isAdActivity(className: String, packageName: String): Boolean {
        if (adActivityClasses.contains(className)) return true
        if (packageName == "com.google.android.gms" && className.contains("ad", ignoreCase = true)) {
            return true
        }
        return ruleEngine.isAdActivityClass(className)
    }

    private fun dismissAdWithRetry() {
        val immediateDismissed = tryDismissCurrentAd()
        if (immediateDismissed) return

        var attempt = 0
        retryRunnable = object : Runnable {
            override fun run() {
                if (currentAdPackage == null) return
                val dismissed = tryDismissCurrentAd()
                if (!dismissed && attempt < MAX_RETRY_ATTEMPTS) {
                    attempt++
                    handler.postDelayed(this, RETRY_INTERVAL_MS)
                }
            }
        }
        handler.postDelayed(retryRunnable!!, RETRY_INTERVAL_MS)
    }

    private fun tryDismissCurrentAd(): Boolean {
        val root = rootInActiveWindow
        if (root != null && findAndTapCloseButton(root)) {
            return true
        }

        performGlobalAction(GLOBAL_ACTION_BACK)
        return false
    }

    private fun findAndTapCloseButton(node: AccessibilityNodeInfo): Boolean {
        val text = node.text?.toString()?.lowercase().orEmpty()
        val desc = node.contentDescription?.toString()?.lowercase().orEmpty()
        val isClickable = node.isClickable
        val isVisible = node.isVisibleToUser

        if (isClickable && isVisible) {
            if (closeButtonKeywords.any { keyword -> text.contains(keyword) || desc.contains(keyword) }) {
                node.performAction(AccessibilityNodeInfo.ACTION_CLICK)
                Log.i(TAG, "Tapped close candidate. text=$text desc=$desc")
                return true
            }
            if (text.isEmpty() && desc.isEmpty() && isCloseButtonByPosition(node)) {
                node.performAction(AccessibilityNodeInfo.ACTION_CLICK)
                Log.i(TAG, "Tapped positional close button")
                return true
            }
        }

        for (i in 0 until node.childCount) {
            val child = node.getChild(i) ?: continue
            if (findAndTapCloseButton(child)) return true
        }
        return false
    }

    private fun isCloseButtonByPosition(node: AccessibilityNodeInfo): Boolean {
        val bounds = android.graphics.Rect()
        node.getBoundsInScreen(bounds)
        val screenWidth = resources.displayMetrics.widthPixels
        val isTopRight = bounds.left > (screenWidth * 0.7) && bounds.top < 300
        val isSmall = bounds.width() < 120 && bounds.height() < 120
        return isTopRight && isSmall
    }

    private fun cancelRetry() {
        retryRunnable?.let(handler::removeCallbacks)
        retryRunnable = null
    }

    override fun onInterrupt() {
        cancelRetry()
    }

    override fun onServiceConnected() {
        super.onServiceConnected()
        Log.i(TAG, "Accessibility service connected")
    }

    override fun onDestroy() {
        cancelRetry()
        super.onDestroy()
    }

    companion object {
        private const val TAG = "AdSkip/Accessibility"
        private const val RETRY_INTERVAL_MS = 500L
        private const val MAX_RETRY_ATTEMPTS = 8
    }
}
