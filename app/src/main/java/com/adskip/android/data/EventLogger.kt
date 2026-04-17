package com.adskip.android.data

import android.util.Log
import javax.inject.Inject
import javax.inject.Singleton

@Singleton
class EventLogger @Inject constructor() {
    fun logBlocked(source: String, type: BlockType) {
        Log.i(TAG, "Blocked ${type.name} source=$source")
    }

    companion object {
        private const val TAG = "AdSkip/Event"
    }
}
