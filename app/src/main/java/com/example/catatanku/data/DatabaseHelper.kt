package com.example.catatanku.data

import android.content.ContentValues
import android.content.Context
import android.database.sqlite.SQLiteDatabase
import android.database.sqlite.SQLiteOpenHelper

/**
 * Kelas pengelola database SQLite.
 *
 * SQLiteOpenHelper otomatis membuat file database saat pertama kali dipakai,
 * dan menyimpannya secara permanen di dalam HP (folder data aplikasi).
 * Jadi data tetap ada walaupun aplikasi ditutup.
 */
class DatabaseHelper(context: Context) :
    SQLiteOpenHelper(context, DATABASE_NAME, null, DATABASE_VERSION) {

    // Dipanggil sekali saja saat database pertama kali dibuat.
    override fun onCreate(db: SQLiteDatabase) {
        val buatTabel = "CREATE TABLE $TABLE_NAME (" +
                "$COLUMN_ID INTEGER PRIMARY KEY AUTOINCREMENT, " +
                "$COLUMN_JUDUL TEXT NOT NULL, " +
                "$COLUMN_ISI TEXT NOT NULL)"
        db.execSQL(buatTabel)
    }

    // Dipanggil jika versi database dinaikkan. Kita buat ulang tabelnya.
    override fun onUpgrade(db: SQLiteDatabase, oldVersion: Int, newVersion: Int) {
        db.execSQL("DROP TABLE IF EXISTS $TABLE_NAME")
        onCreate(db)
    }

    /** Menyimpan catatan baru. Mengembalikan id baris yang baru dibuat. */
    fun tambahCatatan(judul: String, isi: String): Long {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_JUDUL, judul)
            put(COLUMN_ISI, isi)
        }
        val idBaru = db.insert(TABLE_NAME, null, values)
        db.close()
        return idBaru
    }

    /** Mengambil semua catatan, yang terbaru tampil paling atas. */
    fun ambilSemuaCatatan(): List<Catatan> {
        val daftar = mutableListOf<Catatan>()
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_NAME ORDER BY $COLUMN_ID DESC",
            null
        )
        if (cursor.moveToFirst()) {
            do {
                val catatan = Catatan(
                    id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                    judul = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_JUDUL)),
                    isi = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ISI))
                )
                daftar.add(catatan)
            } while (cursor.moveToNext())
        }
        cursor.close()
        db.close()
        return daftar
    }

    /** Mengambil satu catatan berdasarkan id. Null jika tidak ditemukan. */
    fun ambilCatatan(id: Int): Catatan? {
        val db = readableDatabase
        val cursor = db.rawQuery(
            "SELECT * FROM $TABLE_NAME WHERE $COLUMN_ID = ?",
            arrayOf(id.toString())
        )
        val catatan = if (cursor.moveToFirst()) {
            Catatan(
                id = cursor.getInt(cursor.getColumnIndexOrThrow(COLUMN_ID)),
                judul = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_JUDUL)),
                isi = cursor.getString(cursor.getColumnIndexOrThrow(COLUMN_ISI))
            )
        } else {
            null
        }
        cursor.close()
        db.close()
        return catatan
    }

    /** Memperbarui catatan yang sudah ada. Mengembalikan jumlah baris yang diubah. */
    fun updateCatatan(id: Int, judul: String, isi: String): Int {
        val db = writableDatabase
        val values = ContentValues().apply {
            put(COLUMN_JUDUL, judul)
            put(COLUMN_ISI, isi)
        }
        val jumlah = db.update(
            TABLE_NAME,
            values,
            "$COLUMN_ID = ?",
            arrayOf(id.toString())
        )
        db.close()
        return jumlah
    }

    /** Menghapus satu catatan berdasarkan id. Mengembalikan jumlah baris yang dihapus. */
    fun hapusCatatan(id: Int): Int {
        val db = writableDatabase
        val jumlah = db.delete(TABLE_NAME, "$COLUMN_ID = ?", arrayOf(id.toString()))
        db.close()
        return jumlah
    }

    companion object {
        private const val DATABASE_NAME = "catatanku.db"
        private const val DATABASE_VERSION = 1
        private const val TABLE_NAME = "catatan"
        private const val COLUMN_ID = "id"
        private const val COLUMN_JUDUL = "judul"
        private const val COLUMN_ISI = "isi"
    }
}
