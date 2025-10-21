package com.ahim.praktikum3

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.ahim.praktikum3.databinding.ActivityResult2Binding

class ResultActivity2 : AppCompatActivity() {
    private lateinit var binding: ActivityResult2Binding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityResult2Binding.inflate(layoutInflater)
        setContentView(binding.root)

        // Ambil data dari Intent
        val fullName = intent.getStringExtra(EXTRA_FULLNAME)
        val username = intent.getStringExtra(EXTRA_USERNAME)
        val age = intent.getStringExtra(EXTRA_AGE)
        val email = intent.getStringExtra(EXTRA_EMAIL)
        val gender = intent.getStringExtra(EXTRA_GENDER)

        // Tampilkan ke TextView dengan format yang kamu inginkan
        binding.apply {
            tvFullNameLabel.text = "Full Name:"
            tvFullName.text = "Full Name: $fullName"
            tvUsernameLabel.text = "Username:"
            tvUsername.text = "Username: $username"
            tvAgeLabel.text = "Age:"
            tvAge.text = "Age: $age"
            tvEmailLabel.text = "Email:"
            tvEmail.text = "Email: $email"
            tvGenderLabel.text = "Gender:"
            tvGender.text = "Gender: $gender"
        }
    }

    companion object {
        const val EXTRA_FULLNAME = "extra_fullname"
        const val EXTRA_USERNAME = "extra_username"
        const val EXTRA_AGE = "extra_age"
        const val EXTRA_EMAIL = "extra_email"
        const val EXTRA_GENDER = "extra_gender"
    }
}
