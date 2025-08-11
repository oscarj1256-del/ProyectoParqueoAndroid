package com.example.parktothefuture.data

import android.content.Context
import com.example.parktothefuture.model.Parqueadero
import com.google.gson.Gson
import com.google.gson.reflect.TypeToken

/**
 * ReservaStorage es un objeto que actúa como almacenamiento local
 * de las reservas de parqueaderos usando SharedPreferences. *
 * Guarda y recupera la lista de parqueaderos reservados como un JSON.
 */
object ReservaStorage {

    // Nombre del archivo de preferencias donde se guardan las reservas
    private const val PREFS = "reservas_prefs"
    // Clave que se usa para guardar el JSON con las reservas
    private const val CLAVE = "reservas_json"


    // Guarda una nueva reserva en SharedPreferences.
    //context El contexto actual de la aplicación.
    //parqueadero El objeto Parqueadero a guardar como reserva.

    fun guardar(context: Context, parqueadero: Parqueadero) {
        // Obtener las reservas actuales y convertirlas en una lista mutable
        val actuales = obtener(context).toMutableList()
        // Agregar la nueva reserva a la lista
        actuales.add(parqueadero)
        // Converto la lista actualizada en fotrmato JSON usando Gson
        val json = Gson().toJson(actuales)

        // Se guarda el la monda tipo JSON en SharedPreferences
        context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .edit()
            .putString(CLAVE, json)
            .apply()
    }


     // REtorno Una lista de objetos Parqueadero que han sido reservados.

    fun obtener(context: Context): List<Parqueadero> {
        // Leer el JSON guardado, o "[]" si aún no hay datos
        val json = context.getSharedPreferences(PREFS, Context.MODE_PRIVATE)
            .getString(CLAVE, "[]")

        // Definir el tipo de lista
        val tipo = object : TypeToken<List<Parqueadero>>() {}.type
        // Convertir el JSON de vuelta a una lista de Parqueadero
        return Gson().fromJson(json, tipo)
    }
}
