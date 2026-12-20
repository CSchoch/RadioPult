package de.radiopult.app

internal fun resolveRadioName(host: String, reportedName: String?, savedName: String? = null): String =
    reportedName?.trim()?.takeUnless {
        // Manche Radios melden "frname" als Platzhalter.
        it.isEmpty() || it == host || it.equals("frname", ignoreCase = true)
    } ?: savedName ?: host
