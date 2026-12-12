package com.abdullahdemirel.ykstakip

import android.widget.TextView
import java.text.SimpleDateFormat
import java.util.Calendar
import java.util.Locale

// Gerçek projedeki TodoActivity sınıfından kısaltılmış kesit.
private fun updateDateLabel(calendar: Calendar, textView: TextView) {
    val displayFormat = SimpleDateFormat("dd MMMM yyyy", Locale("tr"))
    val databaseKeyFormat = SimpleDateFormat("yyyyMMdd", Locale.getDefault())

    textView.text = displayFormat.format(calendar.time)
    selectedDate = databaseKeyFormat.format(calendar.time)

    if (::todoAdapter.isInitialized) {
        todoAdapter.updateDate(selectedDate)
    }
}
