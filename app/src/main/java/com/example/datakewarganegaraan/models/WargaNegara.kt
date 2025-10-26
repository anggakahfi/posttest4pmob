package com.example.datakewarganegaraan.models

import java.io.Serializable

data class WargaNegara(
    val namaLengkap: String,
    val nik: String,
    val kabupaten: String,
    val kecamatan: String,
    val desa: String,
    val rt: String,
    val rw: String,
    val jenisKelamin: String,
    val statusPernikahan: String
) : Serializable {

    fun getAlamatLengkap(): String {
        return "RT $rt/RW $rw, $desa, $kecamatan, $kabupaten"
    }

    fun getStatusDisplay(): String {
        return "$statusPernikahan"
    }
}