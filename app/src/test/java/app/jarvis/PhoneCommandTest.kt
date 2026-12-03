package app.jarvis

import org.junit.Assert.assertEquals
import org.junit.Assert.assertNull
import org.junit.Assert.assertTrue
import org.junit.Test

class PhoneCommandTest {
    @Test fun calls() {
        assertEquals(Action.Call("Varun"), parseCommand("call Varun"))
        assertEquals(Action.Call("Varun"), parseCommand("call to Varun open phone app"))
        assertEquals(Action.Call("Mom"), parseCommand("Jarvis, can you please call Mom."))
        assertEquals(Action.Call("98765 43210"), parseCommand("dial 98765 43210"))
        assertEquals("9876543210", dialNumber("98765 43210"))
        assertNull(dialNumber("Varun"))
    }

    @Test fun opensApps() {
        assertEquals(Action.OpenApp("YouTube"), parseCommand("open YouTube"))
        assertEquals(Action.OpenApp("camera"), parseCommand("please launch the camera app"))
        assertTrue(isDialerName("Phone"))
        val apps = listOf("YouTube" to "yt", "YouTube Music" to "ytm", "WhatsApp" to "wa")
        assertEquals("yt", matchApp("you tube", apps)?.second)
        assertEquals("wa", matchApp("whats", apps)?.second)
        assertNull(matchApp("you", apps))
    }

    @Test fun laterCallsAreNotPlacedNow() {
        assertNull(parseCommand("call Varun tomorrow"))
        assertTrue(parseCommand("remind me to call Varun in 10 minutes") is Action.AddReminder)
    }
}
