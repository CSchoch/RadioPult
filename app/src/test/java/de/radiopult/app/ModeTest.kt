package de.radiopult.app

import org.junit.Assert.assertEquals
import org.junit.Assert.assertFalse
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class ModeTest {
    @Test fun internetRadioHasTwoNames() {
        listOf("IR", "ir", "AIRABLE_RADIO").forEach {
            val mode = Mode(0, "Radio", it)
            assertTrue(it, mode.isInternetRadio)
            assertEquals(it, R.string.browse_station_list, mode.listTitleRes)
        }
    }

    @Test fun otherSourcesAreNotInternetRadio() {
        listOf("AIRABLE_PODCASTS", "DAB", "FM", "Spotify", "").forEach { assertFalse(it, Mode(0, "", it).isInternetRadio) }
        assertNull(Mode(0, "Podcasts", "AIRABLE_PODCASTS").listTitleRes)
    }
}
