package com.politecnico.internacional.calculadorakotlin.model

import java.text.SimpleDateFormat
import java.util.*

data class Operation(
    val expression: String,
    val result: Double,
    val timestamp: Long = System.currentTimeMillis()
) {
    fun getFormattedResult(): String {
        return if (result % 1.0 == 0.0) {
            result.toInt().toString()
        } else {
            String.format("%.2f", result)
        }
    }

    fun getFormattedTime(): String {
        val dateFormat = SimpleDateFormat("HH:mm:ss", Locale.getDefault())
        return dateFormat.format(Date(timestamp))
    }

    fun getFormattedDate(): String {
        val dateFormat = SimpleDateFormat("dd/MM/yyyy", Locale.getDefault())
        return dateFormat.format(Date(timestamp))
    }
}
