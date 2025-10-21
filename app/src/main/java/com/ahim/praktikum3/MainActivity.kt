package com.ahim.praktikum3

import android.content.Intent
import android.os.Bundle
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.ahim.praktikum3.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {
    private lateinit var binding: ActivityMainBinding
    private var gender = ""

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        binding.apply {
            btnSubmit.setOnClickListener {
                val fullName = etFullName.text.toString()
                val username = etUsername.text.toString()
                val age = etAge.text.toString()
                val email = etEmail.text.toString()
                val password = etPassword.text.toString()
                val confirmPassword = etConfirmPassword.text.toString()

                gender = if (rdbMale.isChecked) "Laki-laki" else "Perempuan"

                // Cek jika password dan konfirmasi berbeda
                if (password != confirmPassword) {
                    Toast.makeText(this@MainActivity, "Password tidak sama!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener // stop di sini, tidak lanjut ke halaman berikut
                }

                // Cek jika ada kolom kosong (opsional, tapi disarankan)
                if (fullName.isEmpty() || username.isEmpty() || age.isEmpty() || email.isEmpty() || password.isEmpty()) {
                    Toast.makeText(this@MainActivity, "Harap isi semua kolom!", Toast.LENGTH_SHORT).show()
                    return@setOnClickListener
                }

                // Jika semua valid, lanjut ke halaman hasil
                val intent = Intent(this@MainActivity, ResultActivity2::class.java).apply {
                    putExtra(ResultActivity2.EXTRA_FULLNAME, fullName)
                    putExtra(ResultActivity2.EXTRA_USERNAME, username)
                    putExtra(ResultActivity2.EXTRA_AGE, age)
                    putExtra(ResultActivity2.EXTRA_EMAIL, email)
                    putExtra(ResultActivity2.EXTRA_GENDER, gender)
                }
                startActivity(intent)
            }
        }

    }
}
