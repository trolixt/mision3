package com.example.mision3

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.viewModels
import androidx.appcompat.app.AppCompatActivity

class PropinaActivity : AppCompatActivity() {

    // Usamos el nombre exacto de tu clase ViewModel
    private val viewModel: PropinaModel by viewModels()

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        // Asegúrate de que el nombre coincida con tu archivo en res/layout
        setContentView(R.layout.activity_main)

        val etMonto = findViewById<EditText>(R.id.etMonto)
        val tvPropina = findViewById<TextView>(R.id.tvPropina)
        val tvTotal = findViewById<TextView>(R.id.tvTotal)

        // Observamos los cambios para actualizar la pantalla
        viewModel.propina.observe(this) { tvPropina.text = it }
        viewModel.total.observe(this) { tvTotal.text = it }

        // Configuración de clics usando los IDs de tu XML
        findViewById<Button>(R.id.btnBueno).setOnClickListener {
            val monto = etMonto.text.toString().toDoubleOrNull() ?: 0.0
            viewModel.calcular(monto, "Bueno")
        }

        findViewById<Button>(R.id.btnRegular).setOnClickListener {
            val monto = etMonto.text.toString().toDoubleOrNull() ?: 0.0
            viewModel.calcular(monto, "Regular")
        }

        findViewById<Button>(R.id.btnMalo).setOnClickListener {
            val monto = etMonto.text.toString().toDoubleOrNull() ?: 0.0
            viewModel.calcular(monto, "Malo")
        }
    }
}