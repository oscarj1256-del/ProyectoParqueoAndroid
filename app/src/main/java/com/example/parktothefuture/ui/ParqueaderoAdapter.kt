package com.example.parktothefuture.ui

import android.view.LayoutInflater
import android.view.ViewGroup
import androidx.recyclerview.widget.RecyclerView
import com.example.parktothefuture.databinding.ItemParqueaderoBinding
import com.example.parktothefuture.model.Parqueadero

class ParqueaderoAdapter(
    private val items: List<Parqueadero>,
    private val onClick: (Parqueadero) -> Unit
) : RecyclerView.Adapter<ParqueaderoAdapter.ViewHolder>() {

    inner class ViewHolder(private val b: ItemParqueaderoBinding) : RecyclerView.ViewHolder(b.root) {
        fun bind(item: Parqueadero) {
            b.tvNombre.text = item.nombre
            b.tvEstado.text = if (item.disponible) "Disponible" else "Reservado"
            b.btnReservar.isEnabled = item.disponible
            b.btnReservar.setOnClickListener { onClick(item) }
        }
    }

    override fun onCreateViewHolder(parent: ViewGroup, viewType: Int): ViewHolder {
        val binding = ItemParqueaderoBinding.inflate(LayoutInflater.from(parent.context), parent, false)
        return ViewHolder(binding)
    }

    override fun onBindViewHolder(holder: ViewHolder, position: Int) = holder.bind(items[position])

    override fun getItemCount() = items.size
}
