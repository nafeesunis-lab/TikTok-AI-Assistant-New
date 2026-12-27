package com.nafees.tiktokaiassistant

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.fragment.app.Fragment
import com.nafees.tiktokaiassistant.databinding.ActivityMainBinding
import com.nafees.tiktokaiassistant.ui.CaptionFragment
import com.nafees.tiktokaiassistant.ui.HashtagFragment
import com.nafees.tiktokaiassistant.ui.HomeFragment
import com.nafees.tiktokaiassistant.ui.IdeaFragment
import com.nafees.tiktokaiassistant.ui.SettingsFragment

class MainActivity : AppCompatActivity() {

    private lateinit var binding: ActivityMainBinding

    private val homeFragment = HomeFragment()
    private val captionFragment = CaptionFragment()
    private val hashtagFragment = HashtagFragment()
    private val ideaFragment = IdeaFragment()
    private val settingsFragment = SettingsFragment()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        binding = ActivityMainBinding.inflate(layoutInflater)
        setContentView(binding.root)

        if (savedInstanceState == null) {
            showFragment(homeFragment)
        }

        binding.bottomNav.setOnItemSelectedListener { item ->
            when (item.itemId) {
                R.id.nav_home -> showFragment(homeFragment)
                R.id.nav_caption -> showFragment(captionFragment)
                R.id.nav_hashtags -> showFragment(hashtagFragment)
                R.id.nav_ideas -> showFragment(ideaFragment)
                R.id.nav_settings -> showFragment(settingsFragment)
                else -> return@setOnItemSelectedListener false
            }
            true
        }
    }

    /** Home screen ke cards se tab change karne ke liye. */
    fun selectTab(itemId: Int) {
        binding.bottomNav.selectedItemId = itemId
    }

    private fun showFragment(fragment: Fragment) {
        supportFragmentManager.beginTransaction()
            .replace(R.id.fragmentContainer, fragment)
            .commit()
    }
}
