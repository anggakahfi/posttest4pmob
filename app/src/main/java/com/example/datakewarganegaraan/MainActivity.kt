package com.example.datakewarganegaraan

import android.os.Bundle
import android.view.View
import android.widget.ArrayAdapter
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.datakewarganegaraan.adapters.WargaNegaraAdapter
import com.example.datakewarganegaraan.databinding.ActivityMainBinding
import com.example.datakewarganegaraan.models.WargaNegara
import com.example.datakewarganegaraan.utils.PreferencesHelper

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding
    private lateinit var preferencesHelper: PreferencesHelper
    private lateinit var adapter: WargaNegaraAdapter
    private val wargaList = mutableListOf<WargaNegara>()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        preferencesHelper = PreferencesHelper(this)

        setupSpinner()
        setupRecyclerView()
        loadData()
        setupListeners()
    }

    private fun setupSpinner() {
        val statusOptions = arrayOf(
            getString(R.string.belum_menikah),
            getString(R.string.menikah),
            getString(R.string.cerai)
        )

        val spinnerAdapter = ArrayAdapter(
            this,
            android.R.layout.simple_spinner_item,
            statusOptions
        )
        spinnerAdapter.setDropDownViewResource(android.R.layout.simple_spinner_dropdown_item)
        binding.spinnerStatusPernikahan.adapter = spinnerAdapter
    }

    private fun setupRecyclerView() {
        adapter = WargaNegaraAdapter(wargaList)
        binding.rvWargaNegara.layoutManager = LinearLayoutManager(this)
        binding.rvWargaNegara.adapter = adapter
    }

    private fun loadData() {
        val savedList = preferencesHelper.getWargaList()
        wargaList.clear()
        wargaList.addAll(savedList)
        adapter.notifyDataSetChanged()
        updateEmptyState()
    }

    private fun setupListeners() {
        binding.btnSimpanData.setOnClickListener {
            simpanData()
        }

        binding.btnResetData.setOnClickListener {
            resetData()
        }
    }

    private fun simpanData() {
        val namaLengkap = binding.etNamaLengkap.text.toString().trim()
        val nik = binding.etNik.text.toString().trim()
        val kabupaten = binding.etKabupaten.text.toString().trim()
        val kecamatan = binding.etKecamatan.text.toString().trim()
        val desa = binding.etDesa.text.toString().trim()
        val rt = binding.etRt.text.toString().trim()
        val rw = binding.etRw.text.toString().trim()

        if (!validateInput(namaLengkap, nik, kabupaten, kecamatan, desa, rt, rw)) {
            Toast.makeText(this, R.string.semua_data_harus_diisi, Toast.LENGTH_SHORT).show()
            return
        }

        val jenisKelamin = when (binding.rgJenisKelamin.checkedRadioButtonId) {
            R.id.rbLakiLaki -> getString(R.string.laki_laki)
            R.id.rbPerempuan -> getString(R.string.perempuan)
            else -> {
                Toast.makeText(this, "Pilih jenis kelamin!", Toast.LENGTH_SHORT).show()
                return
            }
        }

        val statusPernikahan = binding.spinnerStatusPernikahan.selectedItem.toString()

        val warga = WargaNegara(
            namaLengkap = namaLengkap,
            nik = nik,
            kabupaten = kabupaten,
            kecamatan = kecamatan,
            desa = desa,
            rt = rt,
            rw = rw,
            jenisKelamin = jenisKelamin,
            statusPernikahan = statusPernikahan
        )

        preferencesHelper.addWarga(warga)
        loadData()
        clearForm()

        Toast.makeText(this, R.string.data_berhasil_disimpan, Toast.LENGTH_SHORT).show()
    }

    private fun validateInput(vararg inputs: String): Boolean {
        return inputs.all { it.isNotEmpty() }
    }

    private fun clearForm() {
        binding.etNamaLengkap.text?.clear()
        binding.etNik.text?.clear()
        binding.etKabupaten.text?.clear()
        binding.etKecamatan.text?.clear()
        binding.etDesa.text?.clear()
        binding.etRt.text?.clear()
        binding.etRw.text?.clear()
        binding.rgJenisKelamin.clearCheck()
        binding.spinnerStatusPernikahan.setSelection(0)
    }

    private fun resetData() {
        preferencesHelper.clearAllData()
        wargaList.clear()
        adapter.notifyDataSetChanged()
        updateEmptyState()
        clearForm()

        Toast.makeText(this, R.string.semua_data_berhasil_dihapus, Toast.LENGTH_SHORT).show()
    }

    private fun updateEmptyState() {
        if (wargaList.isEmpty()) {
            binding.tvEmptyMessage.visibility = View.VISIBLE
            binding.rvWargaNegara.visibility = View.GONE
        } else {
            binding.tvEmptyMessage.visibility = View.GONE
            binding.rvWargaNegara.visibility = View.VISIBLE
        }
    }
}