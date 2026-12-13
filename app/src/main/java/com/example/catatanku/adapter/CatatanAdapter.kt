package com.example.catatanku.adapter

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.catatanku.R
import com.example.catatanku.data.Catatan

/**
 * Adapter menghubungkan daftar data Catatan dengan RecyclerView.
 * - onClick     : dipanggil saat kartu catatan diketuk (untuk edit)
 * - onLongClick : dipanggil saat kartu catatan ditekan lama (untuk hapus)
 */
class CatatanAdapter(
    private var daftarCatatan: List<Catatan>,
    private val onClick: (Catatan) -> Unit,
    private val onLongClick: (Catatan) -> Unit
) : RecyclerView.Adapter<CatatanAdapter.CatatanViewHolder>() {

    inner class CatatanViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvJudul: TextView = itemView.findViewById(R.id.tvJudul)
        val tvIsi: TextView = itemView.findViewById(R.id.tvIsi)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): CatatanViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_catatan, parent, false)
        return CatatanViewHolder(view)
    }

    override fun onBindViewHolder(holder: CatatanViewHolder, position: Int) {
        val catatan = daftarCatatan[position]
        holder.tvJudul.text = catatan.judul
        holder.tvIsi.text = catatan.isi

        holder.itemView.setOnClickListener { onClick(catatan) }
        holder.itemView.setOnLongClickListener {
            onLongClick(catatan)
            true
        }
    }

    override fun getItemCount(): Int = daftarCatatan.size

    /** Mengganti seluruh isi daftar lalu menyegarkan tampilan. */
    fun perbaruiData(dataBaru: List<Catatan>) {
        daftarCatatan = dataBaru
        notifyDataSetChanged()
    }
}
