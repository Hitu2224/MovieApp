// MainActivity.kt
package com.example.movieapp

import android.animation.AnimatorSet
import android.animation.ObjectAnimator
import android.os.Bundle
import android.view.View
import android.view.animation.OvershootInterpolator
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.example.movieapp.RoomDatabase.FavrtFragment
import com.example.movieapp.RoomDatabase.HomeFragment
import com.example.movieapp.RoomDatabase.SearchFragment
import com.example.movieapp.databinding.ActivityMainBinding

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding


    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)


        loadFragment(HomeFragment())
        binding.bottomNavigationView.selectedItemId = R.id.nav_home



        // nav item select listener
        binding.bottomNavigationView.setOnItemSelectedListener { item ->
            val handled = when (item.itemId) {
                R.id.nav_home -> { loadFragment(HomeFragment()); true }
                R.id.nav_search -> { loadFragment(SearchFragment()); true }
                R.id.nav_fvrt -> { loadFragment(FavrtFragment()); true }
                else -> false
            }

            handled
        }
    }

    // fragment load method
    private fun loadFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(binding.fragmentContainerView.id, fragment)
            .commit()
    }


    }
