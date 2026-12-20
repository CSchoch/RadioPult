package de.radiopult.app.fsapi

import android.util.Log
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale

/**
 * Protokoll der letzten Anfragen an das Radio, zum Teilen aus den Einstellungen
 * (für Fehlerberichte ohne adb). Steht zusätzlich in `adb logcat -s RadioPult`.
 * Nie mit PIN, Passwörtern oder Formulardaten füttern.
 */
object DebugLog {
    private const val MAX_LINES = 600
    private val lines = ArrayDeque<String>()
    private val time = SimpleDateFormat("HH:mm:ss.SSS", Locale.ROOT)

    fun d(message: String) {
        Log.d(LOG_TAG, message)
        synchronized(lines) {
            lines.addLast("${time.format(Date())} $message")
            while (lines.size > MAX_LINES) lines.removeFirst()
        }
    }

    fun text(): String = synchronized(lines) { lines.joinToString("\n") }
}
