package com.abdullahdemirel.ykstakip

import com.google.firebase.database.DataSnapshot
import com.google.firebase.database.DatabaseError
import com.google.firebase.database.ValueEventListener

// Gerçek projedeki TodoActivity sınıfından kısaltılmış kesit.
// Firebase referansının oluşturulduğu özel bölüm paylaşılmamıştır.
private fun attachTodoListener() {
    valueEventListener?.let {
        database?.removeEventListener(it)
    }

    valueEventListener = object : ValueEventListener {
        override fun onDataChange(snapshot: DataSnapshot) {
            todoList.clear()

            for (data in snapshot.children) {
                val todo = data.getValue(Todo::class.java)
                if (todo != null) todoList.add(todo)
            }

            todoAdapter.notifyDataSetChanged()
        }

        override fun onCancelled(error: DatabaseError) {
            // Gerçek uygulamada hata kullanıcıya bildirilir.
        }
    }

    database?.addValueEventListener(valueEventListener as ValueEventListener)
}
override fun onDestroy() {
    super.onDestroy()
    valueEventListener?.let { database?.removeEventListener(it) }
}
