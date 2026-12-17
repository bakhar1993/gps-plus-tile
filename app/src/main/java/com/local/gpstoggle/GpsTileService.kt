package com.local.gpstoggle

import android.app.PendingIntent
import android.content.Intent
import android.graphics.drawable.Icon
import android.os.Build
import android.provider.Settings
import android.service.quicksettings.Tile
import android.service.quicksettings.TileService
import android.widget.Toast

class GpsTileService : TileService() {

    override fun onStartListening() {
        super.onStartListening()
        syncTile(GpsController.isGpsEnabled(this))
    }

    override fun onClick() {
        super.onClick()
        val targetState = !GpsController.isGpsEnabled(this)
        when (GpsController.setGpsEnabled(this, targetState)) {
            ToggleResult.SUCCESS -> syncTile(targetState)
            ToggleResult.NO_PERMISSION -> {
                Toast.makeText(this, R.string.toast_no_permission, Toast.LENGTH_LONG).show()
                launchAndCollapse(
                    Intent(this, MainActivity::class.java).apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK or Intent.FLAG_ACTIVITY_CLEAR_TOP)
                    }
                )
            }
            ToggleResult.FAILED_TO_APPLY -> {
                syncTile(GpsController.isGpsEnabled(this))
                Toast.makeText(this, R.string.toast_failed_to_apply, Toast.LENGTH_LONG).show()
                launchAndCollapse(
                    Intent(Settings.ACTION_LOCATION_SOURCE_SETTINGS).apply {
                        addFlags(Intent.FLAG_ACTIVITY_NEW_TASK)
                    }
                )
            }
        }
    }

    private fun syncTile(enabled: Boolean) {
        val tile = qsTile ?: return
        val stateText = getString(if (enabled) R.string.state_on else R.string.state_off)
        val titleText = getString(R.string.tile_label)

        tile.state = if (enabled) Tile.STATE_ACTIVE else Tile.STATE_INACTIVE
        tile.icon = Icon.createWithResource(
            this,
            if (enabled) R.drawable.ic_gps_on else R.drawable.ic_gps_off
        )

        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.Q) {
            tile.label = titleText
            tile.subtitle = stateText
        } else {
            tile.label = "$titleText: $stateText"
        }

        tile.updateTile()
    }

    private fun launchAndCollapse(intent: Intent) {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.UPSIDE_DOWN_CAKE) {
            val pendingIntent = PendingIntent.getActivity(
                this,
                0,
                intent,
                PendingIntent.FLAG_IMMUTABLE or PendingIntent.FLAG_UPDATE_CURRENT
            )
            startActivityAndCollapse(pendingIntent)
        } else {
            @Suppress("DEPRECATION")
            startActivityAndCollapse(intent)
        }
    }
}
