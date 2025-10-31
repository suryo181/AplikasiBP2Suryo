package com.example.aplikasibp2suryo

import androidx.appcompat.app.AppCompatActivity
import android.os.Bundle
import com.example.aplikasibp2suryo.DashboardFragment
import com.example.aplikasibp2suryo.R

class HomeActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_home)

        // Tampilkan DashboardFragment secara dinamis
        val fragment = DashboardFragment()
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}
