package com.example.playstore

import android.os.Bundle
import android.widget.Toast
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.appcompat.widget.Toolbar
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import androidx.core.view.updatePadding
import androidx.recyclerview.widget.LinearLayoutManager
import androidx.recyclerview.widget.RecyclerView
import com.google.android.material.appbar.AppBarLayout
import com.google.android.material.bottomnavigation.BottomNavigationView

class MainActivity : AppCompatActivity() {
    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        val mainView = findViewById<android.view.View>(R.id.main)
        val appbar = findViewById<AppBarLayout>(R.id.appbar)
        val bottomNav = findViewById<BottomNavigationView>(R.id.bottom_navigation)

        ViewCompat.setOnApplyWindowInsetsListener(mainView) { _, insets ->
            val systemBars = insets.getInsets(WindowInsetsCompat.Type.systemBars())

            // Apply padding to the app bar and bottom navigation to account for the system bars
            appbar.updatePadding(top = systemBars.top)
            bottomNav.updatePadding(bottom = systemBars.bottom)

            insets
        }

        val toolbar = findViewById<Toolbar>(R.id.toolbar)
        setSupportActionBar(toolbar)

        toolbar.setOnMenuItemClickListener { item ->
            when (item.itemId) {
                R.id.action_notifications -> {
                    Toast.makeText(this, "Notifications clicked", Toast.LENGTH_SHORT).show()
                    true
                }

                R.id.action_profile -> {
                    Toast.makeText(this, "Profile clicked", Toast.LENGTH_SHORT).show()
                    true
                }

                else -> false
            }
        }

        val parentRecyclerView: RecyclerView = findViewById(R.id.rv_parent)
        parentRecyclerView.layoutManager = LinearLayoutManager(this)

        val data = ArrayList<Pair<String, List<String>>>()
        data.add("Suggested for you" to listOf("App 1", "App 2", "App 3", "App 4", "App 5"))
        data.add("Recommended for you" to listOf("App 6", "App 7", "App 8", "App 9", "App 10"))
        data.add("Top charts" to listOf("App 11", "App 12", "App 13", "App 14", "App 15"))

        parentRecyclerView.adapter = ParentAdapter(data)

        bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_games -> {
                    Toast.makeText(this, "Games clicked", Toast.LENGTH_SHORT).show()
                    true
                }

                R.id.nav_apps -> {
                    Toast.makeText(this, "Apps clicked", Toast.LENGTH_SHORT).show()
                    true
                }

                R.id.nav_search -> {
                    Toast.makeText(this, "Search clicked", Toast.LENGTH_SHORT).show()
                    true
                }

                R.id.nav_books -> {
                    Toast.makeText(this, "Books clicked", Toast.LENGTH_SHORT).show()
                    true
                }

                else -> false
            }
        }
    }
}
