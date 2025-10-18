package com.example.androidkotlinapp

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.Toast
import com.google.android.material.snackbar.Snackbar
import com.example.androidkotlinapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        // Aktifkan View Binding
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Set nilai awal counter ke 0
        binding.tvCounter.text = "0"

        // Tombol Tambah
        binding.btnAddNumber.setOnClickListener {
            val current = binding.tvCounter.text.toString().toInt()
            val next = current + 1
            binding.tvCounter.text = next.toString()

            // ✅ Tampilkan Toast
            Toast.makeText(this, "Angka bertambah!", Toast.LENGTH_SHORT).show()
        }

        // Tombol Kurang
        binding.btnSubtractNumber.setOnClickListener {
            val current = binding.tvCounter.text.toString().toInt()
            val next = current - 1
            binding.tvCounter.text = next.toString()
        }

        // Tombol Reset
        binding.btnResetNumber.setOnClickListener {
            binding.tvCounter.text = "0"

            // ✅ Tampilkan Snackbar
            Snackbar.make(binding.root, "Angka telah direset", Snackbar.LENGTH_SHORT).show()
        }
    }
}
