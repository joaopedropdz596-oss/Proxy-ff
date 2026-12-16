package com.example.overlayutil

import android.app.Service
import android.content.Intent
import android.graphics.Color
import android.graphics.PixelFormat
import android.os.IBinder
import android.view.Gravity
import android.view.LayoutInflater
import android.view.View
import android.view.WindowManager
import android.widget.*
import androidx.appcompat.app.AlertDialog
import com.google.android.material.tabs.TabLayout

class FloatingService : Service() {
    private var windowManager: WindowManager? = null
    private var bubble: View? = null
    private var menuView: View? = null
    private var isMenuOpen = false

    override fun onCreate() {
        super.onCreate()
        windowManager = getSystemService(WINDOW_SERVICE) as WindowManager
        showBubble()
    }

    private fun layoutParams(width: Int, height: Int): WindowManager.LayoutParams {
        return WindowManager.LayoutParams(
            width,
            height,
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE or WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.TOP or Gravity.START
            x = 20
            y = 180
        }
    }

    private fun showBubble() {
        if (bubble != null) return
        bubble = ImageView(this).apply {
            setImageResource(R.drawable.ic_circle_green) // Certifique-se de ter esse drawable ou use uma cor sólida
            background = null
            setOnClickListener { toggleMenu() }
        }
        // Se não tiver imagem, usa um botão simples:
        /*
        bubble = Button(this).apply { text = "FF" }
        */
        
        windowManager?.addView(bubble, layoutParams(60, 60))
    }

    private fun toggleMenu() {
        if (!isMenuOpen) {
            createMenu()
            isMenuOpen = true
        } else {
            hideMenu()
            isMenuOpen = false
        }
    }

    private fun createMenu() {
        menuView = LayoutInflater.from(this).inflate(R.layout.hack_menu, null)
        
        val params = WindowManager.LayoutParams(
            400, 
            600, 
            WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
            WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE,
            PixelFormat.TRANSLUCENT
        ).apply {
            gravity = Gravity.CENTER
        }

        // Configurar Abas
        val tabLayout = menuView!!.findViewById<TabLayout>(R.id.tabLayout)
        val viewPager = menuView!!.findViewById<androidx.viewpager.widget.ViewPager>(R.id.viewPager)
        
        val adapter = TabAdapter(supportFragmentManager, this)
        viewPager.adapter = adapter
        tabLayout.setupWithViewPager(viewPager)

        // Funções Aimbot
        val btnAim = menuView!!.findViewById<Button>(R.btn_activate_aimbot)
        btnAim.setOnClickListener {
            Toast.makeText(this, "Aimbot Ativado!", Toast.LENGTH_SHORT).show()
            // Aqui entraria a lógica de conexão Shizuku
        }

        // Funções ESP
        val btnEsp = menuView!!.findViewById<Button>(R.btn_activate_esp)
        btnEsp.setOnClickListener {
            Toast.makeText(this, "ESP Ativado!", Toast.LENGTH_SHORT).show()
        }

        windowManager?.addView(menuView, params)
    }

    private fun hideMenu() {
        try {
            windowManager?.removeView(menuView)
        } catch (e: Exception) {}
    }

    override fun onDestroy() {
        super.onDestroy()
        hideMenu()
        bubble?.let { windowManager?.removeView(it) }
    }

    override fun onBind(intent: Intent?): IBinder? = null
}
