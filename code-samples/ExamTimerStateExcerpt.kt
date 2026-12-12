package com.abdullahdemirel.ykstakip

import android.os.CountDownTimer
import java.util.Locale

// Gerçek projedeki SinavModuActivity sınıfından kısaltılmış kesit.
private fun startTimer(millis: Long) {
    timer = object : CountDownTimer(millis, 1000) {
        override fun onTick(millisUntilFinished: Long) {
            kalanMilis = millisUntilFinished

            val hours = (millisUntilFinished / 1000) / 3600
            val minutes = ((millisUntilFinished / 1000) % 3600) / 60
            val seconds = (millisUntilFinished / 1000) % 60

            tvGeriSayim.text = String.format(
                Locale.getDefault(),
                "%02d:%02d:%02d",
                hours,
                minutes,
                seconds
            )

            val elapsedMillis = toplamSinavSuresiMilis - millisUntilFinished
            val startMinute = 10 * 60 + 15
            val elapsedMinute = (elapsedMillis / 1000) / 60
            val currentTotalMinute = startMinute + elapsedMinute

            val currentHour = (currentTotalMinute / 60) % 24
            val currentMinute = currentTotalMinute % 60
            val currentSecond = (elapsedMillis / 1000) % 60

            tvSinavSaati.text = String.format(
                Locale.getDefault(),
                "%02d:%02d:%02d",
                currentHour,
                currentMinute,
                currentSecond
            )
        }

        override fun onFinish() {
            tvGeriSayim.text = "00:00:00"
        }
    }.start()
}
override fun onDestroy() {
    super.onDestroy()
    timer?.cancel()
}
