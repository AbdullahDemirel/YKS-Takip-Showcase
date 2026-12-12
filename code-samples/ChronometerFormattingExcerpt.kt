package com.abdullahdemirel.ykstakip

import java.util.Locale

// Gerçek projedeki ChronometerActivity sınıfından kısaltılmış kesit.
private fun updateDisplay() {
    if (::tvChronometer.isInitialized) {
        val hours = globalSeconds / 3600
        val minutes = (globalSeconds % 3600) / 60
        val seconds = globalSeconds % 60

        tvChronometer.text = String.format(
            Locale.getDefault(),
            "%02d:%02d:%02d",
            hours,
            minutes,
            seconds
        )
    }
}
