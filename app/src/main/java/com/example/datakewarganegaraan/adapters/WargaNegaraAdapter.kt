package com.example.datakewarganegaraan.adapters

import android.view.LayoutInflater
import android.view.View
import android.view.ViewGroup
import android.widget.TextView
import androidx.recyclerview.widget.RecyclerView
import com.example.datakewarganegaraan.R
import com.example.datakewarganegaraan.models.WargaNegara

class WargaNegaraAdapter(private val dataList: MutableList<WargaNegara>) :
    RecyclerView.Adapter<WargaNegaraAdapter.ViewHolder>() {

    class ViewHolder(itemView: View) : RecyclerView.ViewHolder(itemView) {
        val tvNomorUrut: TextView = itemView.findViewById(R.id.tvNomorUrut)
        val tvNama: TextView = itemView.findViewById(R.id.tvNama)
        val tvJenisKelamin: TextView = itemView.findViewById(R.id.tvJenisKelamin)
        val tvStatus: TextView = itemView.findViewById(R.id.tvStatus)
        val tvNik: TextView = itemView.findViewById(R.id.tvNik)
        val tvAlamat: TextView = itemView.findViewById(R.id.tvAlamat)
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val view = LayoutInflater.from(parent.context)
            .inflate(R.layout.item_warga_negara, parent, false)
        return ViewHolder(view)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) {
        val warga = dataList[position]

        holder.tvNomorUrut.text = "${position + 1}."
        holder.tvNama.text = warga.namaLengkap
        holder.tvJenisKelamin.text = "(${warga.jenisKelamin})"
        holder.tvStatus.text = "- ${warga.statusPernikahan}"
        holder.tvNik.text = "NIK: ${warga.nik}"
        holder.tvAlamat.text = "Alamat: ${warga.getAlamatLengkap()}"
    }

    override fun getItemCount(): Int = dataList.size

    fun updateData(newList: List<WargaNegara>) {
        dataList.clear()
        dataList.addAll(newList)
        notifyDataSetChanged()
    }

    fun clearData() {
        dataList.clear()
        notifyDataSetChanged()
    }
}