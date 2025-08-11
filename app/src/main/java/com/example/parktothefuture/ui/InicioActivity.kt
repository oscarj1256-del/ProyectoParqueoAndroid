package com.example.parktothefuture.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.parktothefuture.databinding.ActivityInicioBinding

class InicioActivity : AppCompatActivity() {
    private lateinit var b: ActivityInicioBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityInicioBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.btnVerParqueaderos.setOnClickListener {
            startActivity(Intent(this, ParqueaderosActivity::class.java))
        }

        b.btnVerReservas.setOnClickListener {
            startActivity(Intent(this, ReservasActivity::class.java))
        }
    }
}
