package com.app.jobapp.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import androidx.recyclerview.widget.LinearLayoutManager
import com.app.jobapp.R
import com.app.jobapp.adapter.RecentJobAdapter
import com.app.jobapp.adapter.SuggestedJobAdapter
import com.app.jobapp.databinding.ActivityMainBinding
import com.app.jobapp.fragments.ChatFragment
import com.app.jobapp.fragments.HomeFragment
import com.app.jobapp.fragments.ProfileFragment
import com.app.jobapp.fragments.ExplorerFragment
import com.app.jobapp.fragments.BookmarkFragment
import com.app.jobapp.model.Job

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        // Mặc định load HomeFragment
        loadFragment(HomeFragment())

        setupBottomNavigationView()
    }

    private fun setupBottomNavigationView() {
        binding.bottomNavigationBar.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> loadFragment(HomeFragment())
                R.id.nav_explorer -> loadFragment(ExplorerFragment())
                R.id.nav_bookmark -> loadFragment(BookmarkFragment())
                R.id.nav_chat -> loadFragment(ChatFragment())
                R.id.nav_profile -> loadFragment(ProfileFragment())
                else -> false
            }
        }
    }

    private fun loadFragment(fragment: Fragment): Boolean {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
        return true
    }
}
