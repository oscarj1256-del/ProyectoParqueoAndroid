package com.example.parktothefuture.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import com.example.parktothefuture.data.ReservaStorage
import com.example.parktothefuture.databinding.ActivityConfirmarReservaBinding
import com.example.parktothefuture.model.Parqueadero

class ConfirmarReservaActivity : AppCompatActivity() {

    private lateinit var b: ActivityConfirmarReservaBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityConfirmarReservaBinding.inflate(layoutInflater)
        setContentView(b.root)

        val id = intent.getIntExtra("id", -1)
        val nombre = intent.getStringExtra("nombre") ?: ""

        b.tvParqueadero.text = nombre

        b.btnConfirmar.setOnClickListener {
            if (id != -1) {
                val reserva = Parqueadero(id, nombre, false)
                ReservaStorage.guardar(this, reserva)
            }
            finish() // regresamos a ParqueaderosActivity → se refresca en onResume()
        }
    }
}
