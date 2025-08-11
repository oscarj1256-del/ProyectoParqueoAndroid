package com.example.parktothefuture.ui

import android.content.Intent
import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.recyclerview.widget.LinearLayoutManager
import com.example.parktothefuture.data.DataProvider
import com.example.parktothefuture.data.ReservaStorage
import com.example.parktothefuture.databinding.ActivityParqueaderosBinding
import com.example.parktothefuture.model.Parqueadero

class ParqueaderosActivity : AppCompatActivity() {

    private lateinit var b: ActivityParqueaderosBinding
    private lateinit var adapter: ParqueaderoAdapter

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        b = ActivityParqueaderosBinding.inflate(layoutInflater)
        setContentView(b.root)

        b.rvParqueaderos.layoutManager = LinearLayoutManager(this)
        inicializarAdapter()
    }

    override fun onResume() {
        super.onResume()
        // Cada vez que regresamos a esta pantalla refrescamos la disponibilidad
        inicializarAdapter()
    }

    private fun inicializarAdapter() {
        // Lista base desde el proveedor
        val listaBase = DataProvider.listaInicial()

        // Marcar como ocupados los que ya estén reservados
        val reservados = ReservaStorage.obtener(this)
        reservados.forEach { res ->
            listaBase.find { it.id == res.id }?.disponible = false
        }

        // Filtrar solo los disponibles
        val disponibles = listaBase.filter { it.disponible }.toMutableList()

        adapter = ParqueaderoAdapter(disponibles) { parqueo ->
            val i = Intent(this, ConfirmarReservaActivity::class.java)
            i.putExtra("id", parqueo.id)
            i.putExtra("nombre", parqueo.nombre)
            startActivity(i)
        }
        b.rvParqueaderos.adapter = adapter
    }
}
