package com.example.parktothefuture.data

import com.example.parktothefuture.model.Parqueadero

object DataProvider {
    fun listaInicial(): MutableList<Parqueadero> = mutableListOf(
        Parqueadero(1, "A1", true),
        Parqueadero(2, "A2", true),
        Parqueadero(3, "B1", true),
        Parqueadero(4, "B2", true),
        Parqueadero(5, "C1", true),
        Parqueadero(6, "C2",  true)
    )
}
