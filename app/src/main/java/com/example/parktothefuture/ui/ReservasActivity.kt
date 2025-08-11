package com.example.parktothefuture.ui

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.parktothefuture.data.ReservaStorage
import com.example.parktothefuture.databinding.ActivityReservasBinding

class ReservasActivity : AppCompatActivity() {
    private lateinit var b: ActivityReservasBinding

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityReservasBinding.inflate(layoutInflater)
        setContentView(b.root)

        val lista = ReservaStorage.obtener(this)
        b.rvReservas.layoutManager = LinearLayoutManager(this)
        b.rvReservas.adapter = ParqueaderoAdapter(lista) {}
    }
}
