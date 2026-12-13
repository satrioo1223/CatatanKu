package com.example.catatanku

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.example.catatanku.data.DatabaseHelper
import com.google.android.material.appbar.MaterialToolbar

/**
 * Halaman untuk menambah catatan baru ATAU mengedit catatan lama.
 * Jika mendapat EXTRA_ID, halaman ini menjadi mode "edit".
 */
class AddEditActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var etJudul: EditText
    private lateinit var etIsi: EditText
    private var idCatatan: Int = -1

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_add_edit)

        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { finish() }

        db = DatabaseHelper(this)
        etJudul = findViewById(R.id.etJudul)
        etIsi = findViewById(R.id.etIsi)
        val btnSimpan = findViewById<Button>(R.id.btnSimpan)

        // Ambil id dari halaman sebelumnya. -1 artinya mode tambah baru.
        idCatatan = intent.getIntExtra(EXTRA_ID, -1)

        if (idCatatan != -1) {
            supportActionBar?.title = getString(R.string.edit_catatan)
            val catatan = db.ambilCatatan(idCatatan)
            if (catatan != null) {
                etJudul.setText(catatan.judul)
                etIsi.setText(catatan.isi)
            }
        } else {
            supportActionBar?.title = getString(R.string.tambah_catatan)
        }

        btnSimpan.setOnClickListener { simpan() }
    }

    /** Memeriksa input lalu menyimpan (tambah baru atau update). */
    private fun simpan() {
        val judul = etJudul.text.toString().trim()
        val isi = etIsi.text.toString().trim()

        if (judul.isEmpty()) {
            etJudul.error = "Judul tidak boleh kosong"
            return
        }
        if (isi.isEmpty()) {
            etIsi.error = "Isi catatan tidak boleh kosong"
            return
        }

        if (idCatatan == -1) {
            db.tambahCatatan(judul, isi)
            Toast.makeText(this, "Catatan berhasil disimpan", Toast.LENGTH_SHORT).show()
        } else {
            db.updateCatatan(idCatatan, judul, isi)
            Toast.makeText(this, "Catatan berhasil diperbarui", Toast.LENGTH_SHORT).show()
        }
        finish()
    }

    companion object {
        const val EXTRA_ID = "extra_id"
    }
}
