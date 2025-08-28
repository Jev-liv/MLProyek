package com.example.proyek

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.bumptech.glide.Glide
import com.bumptech.glide.request.RequestOptions
import com.example.proyek.databinding.DetilJamurBinding

class DetilJamur : AppCompatActivity() {
    private lateinit var binding: DetilJamurBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = DetilJamurBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (intent.hasExtra("namaJamur")) {
            val nama = intent.getStringExtra("namaJamur").toString()
            val foto = intent.getStringExtra("fotoJamur").toString()
            val deskripsi = intent.getStringExtra("deskripsiJamur").toString()
            setDetail(foto, nama, deskripsi)
        }

        binding.btnKembali.setOnClickListener {
            onBackPressed()
        }
    }


    private fun setDetail(foto: String, nama: String, deskripsi: String) {
        val requestOptions = RequestOptions()
            .placeholder(R.drawable.ic_launcher_background)
            .error(R.drawable.ic_launcher_background)

        binding.namaJamur.text = nama
        binding.deskripsiJamur.text = deskripsi
        Glide.with(this)
            .load(foto)
            .apply(requestOptions)
            .into(binding.gambarJamur)
    }
}
