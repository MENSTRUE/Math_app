package com.android.matchapp

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.android.matchapp.draw.DrawFragment
import com.android.matchapp.home.HomeFragment
import com.android.matchapp.module.ModuleFragment
import com.android.matchapp.quiz.QuizFragment
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        val bottomNavigationView = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        // 🔑 Fix: paksa icon warna asli, bukan ditint
        bottomNavigationView.itemIconTintList = null

        if (savedInstanceState == null) {
            replaceFragment(HomeFragment())
            bottomNavigationView.selectedItemId = R.id.nav_home
        }

        bottomNavigationView.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> replaceFragment(HomeFragment())
                R.id.nav_module -> replaceFragment(ModuleFragment())
                R.id.nav_quiz -> replaceFragment(QuizFragment())
                R.id.nav_draw -> replaceFragment(DrawFragment())
            }
            true
        }
    }


    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .commit()
    }
}