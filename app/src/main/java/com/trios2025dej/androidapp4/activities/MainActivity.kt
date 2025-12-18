package com.trios2025dej.androidapp4.activities

import android.os.Bundle
import androidx.activity.OnBackPressedCallback
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.google.android.material.bottomnavigation.BottomNavigationView
import com.trios2025dej.androidapp4.R
import com.trios2025dej.androidapp4.fragments.DestinationListFragment
import com.trios2025dej.androidapp4.fragments.FavoriteFragment
import com.trios2025dej.androidapp4.utils.DestinationRepository
import com.trios2025dej.androidapp4.utils.FavoriteManager

class MainActivity : AppCompatActivity() {

    private lateinit var toolbar: androidx.appcompat.widget.Toolbar

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Toolbar setup
        toolbar = findViewById(R.id.toolbar)
        setSupportActionBar(toolbar)

        // Make arrow visible and clickable
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
        toolbar.setNavigationOnClickListener { onBackPressedDispatcher.onBackPressed() }

        // Initialize managers
        FavoriteManager.init(this)
        DestinationRepository.init(this)

        if (savedInstanceState == null) {
            replaceFragment(DestinationListFragment())
        }

        // Bottom navigation
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottomNavigation)
        bottomNav.setOnItemSelectedListener { item ->
            val currentFragment = supportFragmentManager.findFragmentById(R.id.fragment_container)
            when (item.itemId) {
                R.id.nav_categories -> replaceFragment(DestinationListFragment())
                R.id.nav_fav -> replaceFragment(FavoriteFragment())
                R.id.nav_add_city -> {
                    if (currentFragment is DestinationListFragment) {
                        currentFragment.showAddCityDialog()
                    }
                }
            }
            true
        }

        // Physical back button
        onBackPressedDispatcher.addCallback(this, object : OnBackPressedCallback(true) {
            override fun handleOnBackPressed() {
                if (supportFragmentManager.backStackEntryCount > 0) {
                    supportFragmentManager.popBackStack()
                } else {
                    finish()
                }
                updateToolbarArrow()
            }
        })

        updateToolbarArrow()
    }

    private fun replaceFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragment_container, fragment)
            .addToBackStack(null)
            .commit()
        supportFragmentManager.executePendingTransactions()
        updateToolbarArrow()
    }

    private fun updateToolbarArrow() {
        // Always show arrow
        supportActionBar?.setDisplayHomeAsUpEnabled(true)
    }
}
