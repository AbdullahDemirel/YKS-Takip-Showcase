package com.abdullahdemirel.ykstakip

import com.google.firebase.database.DataSnapshot

// Gerçek projedeki SubjectActivity sınıfından kısaltılmış kesit.
// Veritabanı referansının oluşturulduğu bölüm showcase kapsamı dışındadır.
private fun applySubjectProgress(snapshot: DataSnapshot, lessonKey: String) {
    if (subjectList.isEmpty()) return

    var completedCount = 0
    for (i in 0 until subjectList.size) {
        try {
            val key = "${lessonKey}_${subjectList[i].konuAdi}"
            val isChecked = snapshot.child(key)
                .getValue(Boolean::class.java) ?: false

            subjectList[i].tamamlandiMi = isChecked
            if (isChecked) completedCount++
        } catch (e: Exception) {
            continue
        }
    }

    adapter.notifyDataSetChanged()

    if (subjectList.isNotEmpty()) {
        val percentage = (completedCount * 100) / subjectList.size
        tvPercent?.text = "%$percentage"
    }
}
