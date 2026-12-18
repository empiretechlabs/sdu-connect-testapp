package com.ng.empiretechlabs.sduconnect.ui.dashboard

import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Date
import java.util.Locale
import java.util.concurrent.TimeUnit

fun formatListDay(millis: Long): String {
    if (millis <= 0L) return ""
    val now = Calendar.getInstance()
    val then = Calendar.getInstance().apply { timeInMillis = millis }
    val startToday = Calendar.getInstance().apply {
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }.timeInMillis
    val startThat = Calendar.getInstance().apply {
        timeInMillis = millis
        set(Calendar.HOUR_OF_DAY, 0)
        set(Calendar.MINUTE, 0)
        set(Calendar.SECOND, 0)
        set(Calendar.MILLISECOND, 0)
    }.timeInMillis
    val diffDays = TimeUnit.MILLISECONDS.toDays(startToday - startThat).toInt()
    return when {
        diffDays == 0 -> SimpleDateFormat("h:mm a", Locale.getDefault()).format(Date(millis))
        diffDays in 1..6 -> SimpleDateFormat("EEEE", Locale.getDefault()).format(Date(millis))
        else -> SimpleDateFormat("MMM d", Locale.getDefault()).format(Date(millis))
    }
}

fun isRecentlyActive(lastSeenMillis: Long): Boolean {
    return System.currentTimeMillis() - lastSeenMillis < 5 * 60_000L
}

fun kindLabel(kind: String?): String = when (kind) {
    "faculty" -> "Faculty"
    "department" -> "Department"
    "campus" -> "Campus"
    else -> "Group"
}
