package com.adskip.android.data.prefs

import android.content.Context

class UserPreferences(context: Context) {
    private val prefs = context.getSharedPreferences(PREFS_NAME, Context.MODE_PRIVATE)

    val vpnEnabled: Boolean
        get() = prefs.getBoolean(KEY_VPN_ENABLED, false)

    fun setVpnEnabled(enabled: Boolean) {
        prefs.edit().putBoolean(KEY_VPN_ENABLED, enabled).apply()
    }

    companion object {
        private const val PREFS_NAME = "adskip_prefs"
        private const val KEY_VPN_ENABLED = "vpn_enabled"
    }
}
