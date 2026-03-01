package com.example.mision3

import androidx.lifecycle.LiveData
import androidx.lifecycle.MutableLiveData
import androidx.lifecycle.ViewModel

class PropinaModel : ViewModel() {

    private val _propina = MutableLiveData<String>()
    val propina: LiveData<String> get() = _propina

    private val _total = MutableLiveData<String>()
    val total: LiveData<String> get() = _total

    fun calcular(monto: Double, nivel: String) {
        val porcentaje = when (nivel) {
            "Bueno" -> 0.15
            "Regular" -> 0.10
            "Malo" -> 0.05
            else -> 0.0
        }

        val calculoPropina = monto * porcentaje
        val calculoTotal = monto + calculoPropina

        _propina.value = "Propina: S/. ${String.format("%.2f", calculoPropina)}"
        _total.value = "Total: S/. ${String.format("%.2f", calculoTotal)}"
    }
}