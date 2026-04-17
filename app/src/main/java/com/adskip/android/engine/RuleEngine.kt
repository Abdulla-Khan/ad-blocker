package com.adskip.android.engine

import android.content.Context
import android.util.Log
import com.adskip.android.R
import dagger.hilt.android.qualifiers.ApplicationContext
import java.util.concurrent.CopyOnWriteArraySet
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class RuleEngine @Inject constructor(
    @ApplicationContext private val context: Context
) {
    private val blockedDomains = CopyOnWriteArraySet<String>()
    private val extraAdActivityPatterns = CopyOnWriteArraySet(
        setOf("overlay", "interstitial", "adactivity")
    )

    init {
        loadBundledRules()
    }

    fun isBlockedDomain(domain: String): Boolean {
        val lower = domain.lowercase()
        return blockedDomains.any { blocked ->
            lower == blocked || lower.endsWith(".$blocked")
        }
    }

    fun isAdActivityClass(className: String): Boolean {
        return extraAdActivityPatterns.any { className.contains(it, ignoreCase = true) }
    }

    fun updateDomains(newDomains: Set<String>) {
        blockedDomains.clear()
        blockedDomains.addAll(newDomains.map { it.trim().lowercase() }.filter { it.isNotBlank() })
    }

    fun getDomainCount(): Int = blockedDomains.size

    private fun loadBundledRules() {
        runCatching {
            context.resources.openRawResource(R.raw.ad_domains)
                .bufferedReader()
                .lineSequence()
                .map { it.trim() }
                .filter { it.isNotBlank() && !it.startsWith("#") }
                .forEach { blockedDomains.add(it.lowercase()) }
        }.onSuccess {
            Log.i(TAG, "Loaded ${blockedDomains.size} bundled domain rules")
        }.onFailure {
            Log.w(TAG, "Failed to load bundled rules", it)
        }
    }

    companion object {
        private const val TAG = "AdSkip/Rules"
    }
}
