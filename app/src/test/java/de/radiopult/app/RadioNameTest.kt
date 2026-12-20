package de.radiopult.app

import org.junit.Assert.assertEquals
import org.junit.Test

class RadioNameTest {
    private val host = "192.0.2.42"

    @Test
    fun placeholderKeepsTheSavedName() {
        assertEquals("Kitchen radio", resolveRadioName(host, " FRNAME ", "Kitchen radio"))
    }

    @Test
    fun placeholderUsesTheAddressUntilANameIsKnown() {
        assertEquals(host, resolveRadioName(host, "frname"))
    }

    @Test
    fun validReportedNameReplacesTheSavedName() {
        assertEquals("Living room", resolveRadioName(host, " Living room ", "Kitchen radio"))
    }

    @Test
    fun missingNameKeepsTheSavedName() {
        assertEquals("Kitchen radio", resolveRadioName(host, null, "Kitchen radio"))
        assertEquals("Kitchen radio", resolveRadioName(host, " ", "Kitchen radio"))
        assertEquals("Kitchen radio", resolveRadioName(host, host, "Kitchen radio"))
    }
}
