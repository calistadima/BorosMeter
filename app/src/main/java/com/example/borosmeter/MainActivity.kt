package com.example.borosmeter

import android.graphics.Color
import android.os.Bundle
import android.widget.*
import androidx.appcompat.app.AppCompatActivity

class MainActivity : AppCompatActivity() {

    private lateinit var inputBudget: EditText
    private lateinit var inputPengeluaran: EditText
    private lateinit var btnHitung: Button
    private lateinit var tvHasil: TextView
    private lateinit var progressBar: ProgressBar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        inputBudget = findViewById(R.id.inputBudget)
        inputPengeluaran = findViewById(R.id.inputPengeluaran)
        btnHitung = findViewById(R.id.btnHitung)
        tvHasil = findViewById(R.id.tvHasil)
        progressBar = findViewById(R.id.progressBar)

        btnHitung.setOnClickListener {

            val budgetStr = inputBudget.text.toString()
            val pengeluaranStr = inputPengeluaran.text.toString()

            if (budgetStr.isEmpty() || pengeluaranStr.isEmpty()) {
                tvHasil.text = "Isi semua data dulu!"
                tvHasil.setTextColor(Color.RED)
                return@setOnClickListener
            }

            val budget = budgetStr.toDoubleOrNull()
            val pengeluaran = pengeluaranStr.toDoubleOrNull()

            if (budget == null || pengeluaran == null) {
                tvHasil.text = "Input harus angka!"
                tvHasil.setTextColor(Color.RED)
                return@setOnClickListener
            }

            if (budget == 0.0) {
                tvHasil.text = "Budget tidak boleh 0!"
                tvHasil.setTextColor(Color.RED)
                return@setOnClickListener
            }

            val persen = (pengeluaran / budget) * 100

            val status = when {
                persen < 50 -> "Hemat 👍"
                persen in 50.0..80.0 -> "Cukup 😐"
                persen in 80.0..100.0 -> "Boros ⚠️"
                else -> "Sultan Mode 💀"
            }

            // warna meter + text
            val color = when {
                persen < 50 -> Color.parseColor("#4CAF50") // hijau
                persen <= 80 -> Color.parseColor("#FF8F00") // kuning
                else -> Color.parseColor("#F44336") // merah
            }

            tvHasil.setTextColor(color)
            progressBar.progressTintList = android.content.res.ColorStateList.valueOf(color)

            val persenText = "Pemakaian: ${"%.1f".format(persen)}%\n"
            val statusText = "Status: $status"

            val spannable = android.text.SpannableString(persenText + statusText)
            spannable.setSpan(
                android.text.style.ForegroundColorSpan(Color.parseColor("#FF8F00")),
                0,
                persenText.length,
                android.text.Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )
            val statusColor = when {
                persen < 50 -> Color.parseColor("#4CAF50")
                persen <= 80 -> Color.parseColor("#FF8F00")
                else -> Color.parseColor("#F44336")
            }

            spannable.setSpan(
                android.text.style.ForegroundColorSpan(statusColor),
                persenText.length,
                spannable.length,
                android.text.Spannable.SPAN_EXCLUSIVE_EXCLUSIVE
            )

            tvHasil.text = spannable

            progressBar.progress = persen.toInt().coerceAtMost(100)
        }
    }
}