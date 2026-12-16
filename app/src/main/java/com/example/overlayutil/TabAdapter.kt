package com.example.overlayutil

import androidx.fragment.app.Fragment
import androidx.fragment.app.FragmentManager
import androidx.fragment.app.FragmentPagerAdapter

class TabAdapter(fm: FragmentManager, private val context: FloatingService) : 
    FragmentPagerAdapter(fm, BEHAVIOR_RESUME_ONLY_CURRENT_FRAGMENT) {

    override fun getItem(position: Int): Fragment {
        return when (position) {
            0 -> AimbotFragment() // Primeira aba
            1 -> EspFragment()     // Segunda aba
            else -> Fragment()
        }
    }

    override fun getCount(): Int {
        return 2 // Número de abas
    }

    override fun getPageTitle(position: Int): CharSequence? {
        return when (position) {
            0 -> "AIMBOT"
            1 -> "ESP / CHAMS"
            else -> null
        }
    }
    }
