package com.local.gpstoggle

import android.app.Activity
import android.app.AlertDialog
import android.app.StatusBarManager
import android.content.ClipData
import android.content.ClipboardManager
import android.content.ComponentName
import android.content.Intent
import android.graphics.drawable.Icon
import android.os.Build
import android.os.Bundle
import android.provider.Settings
import android.service.quicksettings.TileService
import android.view.View
import android.view.WindowInsets
import android.widget.Button
import android.widget.TextView
import android.widget.Toast

class MainActivity : Activity() {

    private lateinit var tvPermissionStatus: TextView
    private lateinit var tvGpsStatus: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        applyEdgeToEdgeInsets(findViewById(R.id.rootScroll))

        tvPermissionStatus = findViewById(R.id.tvPermissionStatus)
        tvGpsStatus = findViewById(R.id.tvGpsStatus)

        val btnTestToggle = findViewById<Button>(R.id.btnTestToggle)
        val btnAddTile = findViewById<Button>(R.id.btnAddTile)
        val btnOpenLocationSettings = findViewById<Button>(R.id.btnOpenLocationSettings)
        val tvAdbCommand = findViewById<TextView>(R.id.tvAdbCommand)
        val btnCopyAdb = findViewById<Button>(R.id.btnCopyAdb)
        val tvShellCommand = findViewById<TextView>(R.id.tvShellCommand)
        val btnCopyShell = findViewById<Button>(R.id.btnCopyShell)
        val btnPrivacy = findViewById<Button>(R.id.btnPrivacy)

        val shellCmd = "pm grant $packageName android.permission.WRITE_SECURE_SETTINGS"
        val adbCmd = "adb shell $shellCmd"

        tvAdbCommand.text = adbCmd
        tvShellCommand.text = shellCmd

        btnTestToggle.setOnClickListener {
            val targetState = !GpsController.isGpsEnabled(this)
            when (GpsController.setGpsEnabled(this, targetState)) {
                ToggleResult.SUCCESS -> {
                    TileService.requestListeningState(
                        this,
                        ComponentName(this, GpsTileService::class.java)
                    )
                    val msg = if (targetState) R.string.toast_gps_enabled else R.string.toast_gps_disabled
                    Toast.makeText(this, msg, Toast.LENGTH_SHORT).show()
                }
                ToggleResult.NO_PERMISSION -> {
                    Toast.makeText(this, R.string.toast_no_permission, Toast.LENGTH_LONG).show()
                }
                ToggleResult.FAILED_TO_APPLY -> {
                    Toast.makeText(this, R.string.toast_failed_to_apply, Toast.LENGTH_LONG).show()
                    startActivity(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))
                }
            }
            updateStatusViews()
        }

        btnAddTile.setOnClickListener {
            requestAddQuickSettingsTile()
        }

        btnOpenLocationSettings.setOnClickListener {
            startActivity(Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS))
        }

        btnCopyAdb.setOnClickListener {
            copyToClipboard("ADB command", adbCmd)
        }

        btnCopyShell.setOnClickListener {
            copyToClipboard("Shell command", shellCmd)
        }

        btnPrivacy.setOnClickListener {
            AlertDialog.Builder(this)
                .setTitle(R.string.privacy_title)
                .setMessage(R.string.privacy_message)
                .setPositiveButton(R.string.dialog_ok, null)
                .show()
        }
    }

    override fun onResume() {
        super.onResume()
        updateStatusViews()
    }

    private fun applyEdgeToEdgeInsets(targetView: View) {
        val baseLeft = targetView.paddingLeft
        val baseTop = targetView.paddingTop
        val baseRight = targetView.paddingRight
        val baseBottom = targetView.paddingBottom

        targetView.setOnApplyWindowInsetsListener { view, insets ->
            if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.R) {
                val bars = insets.getInsets(
                    WindowInsets.Type.systemBars() or WindowInsets.Type.displayCutout()
                )
                view.setPadding(
                    baseLeft + bars.left,
                    baseTop + bars.top,
                    baseRight + bars.right,
                    baseBottom + bars.bottom
                )
            } else {
                @Suppress("DEPRECATION")
                view.setPadding(
                    baseLeft + insets.systemWindowInsetLeft,
                    baseTop + insets.systemWindowInsetTop,
                    baseRight + insets.systemWindowInsetRight,
                    baseBottom + insets.systemWindowInsetBottom
                )
            }
            insets
        }
        targetView.requestApplyInsets()
    }

    private fun updateStatusViews() {
        val granted = GpsController.hasWriteSecureSettingsPermission(this)
        if (granted) {
            tvPermissionStatus.text = getString(R.string.status_granted)
            tvPermissionStatus.setTextColor(getColor(R.color.status_ok))
        } else {
            tvPermissionStatus.text = getString(R.string.status_denied)
            tvPermissionStatus.setTextColor(getColor(R.color.status_error))
        }

        val gpsOn = GpsController.isGpsEnabled(this)
        tvGpsStatus.text = getString(
            if (gpsOn) R.string.gps_current_on else R.string.gps_current_off
        )
    }

    private fun requestAddQuickSettingsTile() {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.TIRAMISU) {
            val statusBarManager = getSystemService(StatusBarManager::class.java)
            if (statusBarManager == null) {
                Toast.makeText(this, R.string.toast_add_tile_manual, Toast.LENGTH_LONG).show()
                return
            }
            statusBarManager.requestAddTileService(
                ComponentName(this, GpsTileService::class.java),
                getString(R.string.tile_label),
                Icon.createWithResource(this, R.drawable.ic_gps_on),
                mainExecutor
            ) { resultCode ->
                val messageRes = when (resultCode) {
                    StatusBarManager.TILE_ADD_REQUEST_RESULT_TILE_ADDED ->
                        R.string.toast_tile_added
                    StatusBarManager.TILE_ADD_REQUEST_RESULT_TILE_ALREADY_ADDED ->
                        R.string.toast_tile_already_added
                    StatusBarManager.TILE_ADD_REQUEST_RESULT_TILE_NOT_ADDED ->
                        R.string.toast_tile_not_added
                    else ->
                        R.string.toast_add_tile_manual
                }
                Toast.makeText(this, messageRes, Toast.LENGTH_SHORT).show()
            }
        } else {
            Toast.makeText(this, R.string.toast_add_tile_manual, Toast.LENGTH_LONG).show()
        }
    }

    private fun copyToClipboard(label: String, text: String) {
        val clipboard = getSystemService(ClipboardManager::class.java)
        clipboard?.setPrimaryClip(ClipData.newPlainText(label, text))
        Toast.makeText(this, R.string.toast_copied, Toast.LENGTH_SHORT).show()
    }
}
