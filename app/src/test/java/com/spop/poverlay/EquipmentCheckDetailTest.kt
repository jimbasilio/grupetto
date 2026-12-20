package com.spop.poverlay

import com.spop.poverlay.sensor.interfaces.EquipmentProvider
import com.spop.poverlay.sensor.interfaces.EquipmentStatus
import org.junit.Assert.assertEquals
import org.junit.Test

class EquipmentCheckDetailTest {

    @Test
    fun includesInstalledAfferFreeProviderWhenErgReady() {
        val status = EquipmentStatus(
            message = "Installed AfferFree connected · USB",
            connected = true,
            provider = EquipmentProvider.Installed,
        )
        assertEquals(
            "Installed AfferFree · ERG ready",
            equipmentCheckDetail(status, isTread = false, reporting = true, ergReady = true),
        )
    }

    @Test
    fun includesBuiltInAfferFreeProviderWhenReadingMetrics() {
        val status = EquipmentStatus(
            message = "Built-in AfferFree connected · USB",
            connected = true,
            provider = EquipmentProvider.BuiltIn,
        )
        assertEquals(
            "Built-in AfferFree · Reading power and cadence",
            equipmentCheckDetail(status, isTread = false, reporting = true, ergReady = false),
        )
    }

    @Test
    fun preservesFallbackCopyWhenProviderUnknown() {
        assertEquals(
            "Pedal or walk a few seconds",
            equipmentCheckDetail(status = null, isTread = false, reporting = false, ergReady = false),
        )
    }
}
