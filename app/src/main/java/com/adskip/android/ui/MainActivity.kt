package com.adskip.android.ui

import android.app.Activity
import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.activity.result.contract.ActivityResultContracts
import android.net.VpnService
import com.adskip.android.R
import com.adskip.android.databinding.ActivityMainBinding
import com.adskip.android.service.AdVpnService
import dagger.hilt.android.AndroidEntryPoint

@AndroidEntryPoint
class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private val vpnPermissionLauncher = registerForActivityResult(
        ActivityResultContracts.StartActivityForResult()
    ) { result ->
        if (result.resultCode == Activity.RESULT_OK) {
            startVpnService()
        } else {
            Toast.makeText(this, R.string.vpn_permission_denied, Toast.LENGTH_SHORT).show()
        }
    }

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.enableVpnButton.setOnClickListener { requestVpnPermission() }
        binding.stopVpnButton.setOnClickListener { stopVpnService() }
    }

    private fun requestVpnPermission() {
        val intent = VpnService.prepare(this)
        if (intent != null) {
            vpnPermissionLauncher.launch(intent)
        } else {
            startVpnService()
        }
    }

    private fun startVpnService() {
        startForegroundService(
            Intent(this, AdVpnService::class.java).setAction(AdVpnService.ACTION_START)
        )
        Toast.makeText(this, R.string.vpn_temporarily_disabled, Toast.LENGTH_SHORT).show()
    }

    private fun stopVpnService() {
        startService(
            Intent(this, AdVpnService::class.java).setAction(AdVpnService.ACTION_STOP)
        )
        Toast.makeText(this, R.string.vpn_stopped, Toast.LENGTH_SHORT).show()
    }
}
