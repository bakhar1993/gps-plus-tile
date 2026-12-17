package com.local.gpstoggle

import android.Manifest
import android.content.Context
import android.content.pm.PackageManager
import android.location.LocationManager
import android.os.Build
import android.provider.Settings

enum class ToggleResult {
    SUCCESS,
    NO_PERMISSION,
    FAILED_TO_APPLY
}

object GpsController {

    fun hasWriteSecureSettingsPermission(context: Context): Boolean {
        return context.checkSelfPermission(Manifest.permission.WRITE_SECURE_SETTINGS) ==
            PackageManager.PERMISSION_GRANTED
    }

    @Suppress("DEPRECATION")
    fun isGpsEnabled(context: Context): Boolean {
        if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
            val locationManager = context.getSystemService(LocationManager::class.java)
            if (locationManager != null) {
                return locationManager.isLocationEnabled
            }
        }
        val mode = Settings.Secure.getInt(
            context.contentResolver,
            Settings.Secure.LOCATION_MODE,
            Settings.Secure.LOCATION_MODE_OFF
        )
        return mode != Settings.Secure.LOCATION_MODE_OFF
    }

    @Suppress("DEPRECATION")
    fun setGpsEnabled(context: Context, enabled: Boolean): ToggleResult {
        if (!hasWriteSecureSettingsPermission(context)) {
            return ToggleResult.NO_PERMISSION
        }

        val targetMode = if (enabled) {
            Settings.Secure.LOCATION_MODE_HIGH_ACCURACY
        } else {
            Settings.Secure.LOCATION_MODE_OFF
        }

        val written = try {
            Settings.Secure.putInt(
                context.contentResolver,
                Settings.Secure.LOCATION_MODE,
                targetMode
            )
        } catch (_: SecurityException) {
            return ToggleResult.NO_PERMISSION
        }

        if (!written) {
            return ToggleResult.FAILED_TO_APPLY
        }

        val storedMode = Settings.Secure.getInt(
            context.contentResolver,
            Settings.Secure.LOCATION_MODE,
            -1
        )
        val applied = storedMode == targetMode || isGpsEnabled(context) == enabled
        return if (applied) ToggleResult.SUCCESS else ToggleResult.FAILED_TO_APPLY
    }
}
