package com.example.aplikasibp2suryo

import android.content.Intent
import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import android.widget.*
import com.example.aplikasibp2suryo.MainActivity
import com.example.aplikasibp2suryo.R

class RegisterActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_register)

        val rgGender: RadioGroup = findViewById(R.id.rg_gender)
        val cbAgree: CheckBox = findViewById(R.id.cb_agree)
        val spinnerCity: Spinner = findViewById(R.id.spinner_city)
        val btnSubmit: Button = findViewById(R.id.btn_submit_register)
        val btnBack: Button = findViewById(R.id.btn_back)

        btnSubmit.setOnClickListener {
            val selectedGenderId = rgGender.checkedRadioButtonId
            val selectedGenderText = if (selectedGenderId != -1) {
                findViewById<RadioButton>(selectedGenderId).text.toString()
            } else {
                "Belum dipilih"
            }

            val isAgreed = cbAgree.isChecked
            val selectedCity = spinnerCity.selectedItem.toString()

            Toast.makeText(
                this,
                "Jenis Kelamin: $selectedGenderText\nSetuju: $isAgreed\nDomisili: $selectedCity",
                Toast.LENGTH_LONG
            ).show()
        }

        btnBack.setOnClickListener {
            val intent = Intent(this, MainActivity::class.java)
            startActivity(intent)
        }
    }
}