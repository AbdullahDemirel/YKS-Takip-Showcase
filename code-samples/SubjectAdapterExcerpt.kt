package com.abdullahdemirel.ykstakip

// Gerçek projedeki SubjectAdapter sınıfından kısaltılmış kesit.
override fun onBindViewHolder(holder: SubjectViewHolder, position: Int) {
    val subject = subjectList[position]

    holder.tvSubjectName.text = subject.konuAdi

    // Geri dönüştürülen satırın eski listener'ını temizle.
    holder.cbSubject.setOnCheckedChangeListener(null)
    holder.cbSubject.isChecked = subject.tamamlandiMi

    holder.cbSubject.setOnCheckedChangeListener { _, isChecked ->
        subject.tamamlandiMi = isChecked
        onSubjectClick(subject)
    }
}
