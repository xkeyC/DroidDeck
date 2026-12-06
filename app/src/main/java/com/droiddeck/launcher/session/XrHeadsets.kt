package com.droiddeck.launcher.session

import android.os.Build

/**
 * Headsets that run SteamVR through the OpenXR immersive activity. Quest-only driver defaults and
 * compatibility workarounds stay in [QuestExperimental].
 */
object XrHeadsets {
    private val PICO_DEVICES = setOf("swan")

    internal fun pico(device: String, manufacturer: String): Boolean =
        manufacturer.equals("Pico", ignoreCase = true) && device in PICO_DEVICES

    internal fun immersive(model: String, device: String, manufacturer: String): Boolean =
        QuestExperimental.supported(model, device, manufacturer) || pico(device, manufacturer)

    fun isImmersive(): Boolean = immersive(Build.MODEL, Build.DEVICE, Build.MANUFACTURER)
    fun isPico(): Boolean = pico(Build.DEVICE, Build.MANUFACTURER)
}
