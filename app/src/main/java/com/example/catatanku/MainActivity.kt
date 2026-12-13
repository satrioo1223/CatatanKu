package com.example.catatanku

import android.content.Intent
import android.os.Bundle
import android.view.View
import androidx.appcompat.app.AlertDialog
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.example.catatanku.adapter.CatatanAdapter
import com.example.catatanku.data.Catatan
import com.example.catatanku.data.DatabaseHelper
import com.google.android.material.appbar.MaterialToolbar
import com.google.android.material.floatingactionbutton.FloatingActionButton

/**
 * Halaman utama: menampilkan daftar catatan dari database SQLite.
 */
class MainActivity : AppCompatActivity() {

    private lateinit var db: DatabaseHelper
    private lateinit var adapter: CatatanAdapter
    private lateinit var recyclerView: RecyclerView
    private lateinit var emptyState: View

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Pasang toolbar sebagai action bar.
        val toolbar = findViewById<MaterialToolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        db = DatabaseHelper(this)
        recyclerView = findViewById(R.id.rvCatatan)
        emptyState = findViewById(R.id.emptyState)

        // Siapkan adapter: klik = edit, tekan lama = hapus.
        adapter = CatatanAdapter(
            emptyList(),
            onClick = { catatan -> bukaEdit(catatan) },
            onLongClick = { catatan -> konfirmasiHapus(catatan) }
        )
        recyclerView.layoutManager = LinearLayoutManager(this)
        recyclerView.adapter = adapter

        // Tombol + untuk menambah catatan.
        val fabTambah = findViewById<FloatingActionButton>(R.id.fabTambah)
        fabTambah.setOnClickListener { bukaTambah() }
    }

    // onResume dipanggil setiap kali halaman ini muncul lagi,
    // sehingga daftar selalu segar setelah tambah/edit.
    override fun onResume() {
        super.onResume()
        muatData()
    }

    /** Membaca semua catatan dari database lalu menampilkannya. */
    private fun muatData() {
        val daftar = db.ambilSemuaCatatan()
        adapter.perbaruiData(daftar)

        if (daftar.isEmpty()) {
            emptyState.visibility = View.VISIBLE
            recyclerView.visibility = View.GONE
        } else {
            emptyState.visibility = View.GONE
            recyclerView.visibility = View.VISIBLE
        }
    }

    private fun bukaTambah() {
        startActivity(Intent(this, AddEditActivity::class.java))
    }

    private fun bukaEdit(catatan: Catatan) {
        val intent = Intent(this, AddEditActivity::class.java)
        intent.putExtra(AddEditActivity.EXTRA_ID, catatan.id)
        startActivity(intent)
    }

    /** Menampilkan dialog konfirmasi sebelum menghapus. */
    private fun konfirmasiHapus(catatan: Catatan) {
        AlertDialog.Builder(this)
            .setTitle("Hapus Catatan")
            .setMessage("Yakin ingin menghapus catatan \"" + catatan.judul + "\"?")
            .setPositiveButton("Hapus") { _, _ ->
                db.hapusCatatan(catatan.id)
                muatData()
            }
            .setNegativeButton("Batal", null)
            .show()
    }
}
