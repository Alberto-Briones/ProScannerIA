package com.example.proscanneria.controller

import android.content.Intent
import android.os.Bundle
import android.os.Handler
import android.os.Looper
import androidx.appcompat.app.AppCompatActivity
import com.example.proscanneria.R

class SplashActivity : AppCompatActivity() {

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.splashactivity)

        Handler(Looper.getMainLooper()).postDelayed({
            val intent = Intent(this, DocumentsActivity::class.java)
            startActivity(intent)
            finish()
        }, 2500)
    }
}
