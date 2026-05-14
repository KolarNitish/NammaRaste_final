package com.nammaraste.health.utils

import java.text.SimpleDateFormat
import java.util.*

object DateUtils {
    private val formatter = SimpleDateFormat("dd MMM yyyy, hh:mm a", Locale.getDefault())

    fun formatTimestamp(millis: Long): String = formatter.format(Date(millis))
}
