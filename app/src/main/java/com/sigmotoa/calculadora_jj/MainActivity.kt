package com.sigmotoa.calculadora_jj

import android.os.Bundle
import android.text.Editable
import android.text.TextWatcher
import android.widget.Toast
import androidx.appcompat.app.AppCompatActivity
import com.google.android.material.button.MaterialButton
import com.google.android.material.textfield.TextInputEditText
import android.widget.TextView
import java.text.DecimalFormat
import java.text.NumberFormat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    // Referencias a los elementos de la UI
    private lateinit var etPrecio: TextInputEditText
    private lateinit var etCostoAdicional: TextInputEditText
    private lateinit var etPorcentaje: TextInputEditText
    private lateinit var btnCalcular: MaterialButton
    private lateinit var btnLimpiar: MaterialButton
    private lateinit var tvPrecioBase: TextView
    private lateinit var tvCostoAdicional: TextView
    private lateinit var tvCostoTotal: TextView
    private lateinit var tvPorcentajeAplicado: TextView
    private lateinit var tvPrecioFinal: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializar las vistas
        inicializarVistas()

        // Configurar los listeners
        configurarListeners()
    }

    private fun inicializarVistas() {
        etPrecio = findViewById(R.id.etPrecio)
        etCostoAdicional = findViewById(R.id.etCostoAdicional)
        etPorcentaje = findViewById(R.id.etPorcentaje)
        btnCalcular = findViewById(R.id.btnCalcular)
        btnLimpiar = findViewById(R.id.btnLimpiar)
        tvPrecioBase = findViewById(R.id.tvPrecioBase)
        tvCostoAdicional = findViewById(R.id.tvCostoAdicional)
        tvCostoTotal = findViewById(R.id.tvCostoTotal)
        tvPorcentajeAplicado = findViewById(R.id.tvPorcentajeAplicado)
        tvPrecioFinal = findViewById(R.id.tvPrecioFinal)

        // Configurar formato de pesos en tiempo real para el precio base
        configurarFormatoPesos(etPrecio)
        configurarFormatoPesos(etCostoAdicional)
    }

    private fun configurarListeners() {
        btnCalcular.setOnClickListener {
            calcular()
        }

        btnLimpiar.setOnClickListener {
            limpiarCampos()
        }
    }

    private fun calcular() {
        // Obtener el precio base (extrayendo el valor numérico del formato $X,XXX)
        val precioBaseStr = etPrecio.text.toString()
        if (precioBaseStr.isEmpty()) {
            mostrarError("Por favor ingrese un precio base")
            return
        }

        val precioBase = obtenerValorNumerico(precioBaseStr)
        if (precioBase <= 0) {
            mostrarError("Por favor ingrese un precio base válido")
            return
        }

        // Mostrar el precio base
        tvPrecioBase.text = formatearMoneda(precioBase)

        // Obtener el costo adicional (extrayendo el valor numérico del formato $X,XXX)
        val costoAdicionalStr = etCostoAdicional.text.toString()
        val costoAdicional = if (costoAdicionalStr.isEmpty()) {
            0.0
        } else {
            obtenerValorNumerico(costoAdicionalStr)
        }

        if (costoAdicional < 0) {
            mostrarError("El costo adicional no puede ser negativo")
            return
        }

        // Mostrar el costo adicional
        tvCostoAdicional.text = formatearMoneda(costoAdicional)

        // Calcular el costo total (precio base + costo adicional)
        val costoTotal = precioBase + costoAdicional
        tvCostoTotal.text = formatearMoneda(costoTotal)

        // Obtener el porcentaje
        val porcentajeStr = etPorcentaje.text.toString()
        val porcentaje = if (porcentajeStr.isEmpty()) {
            0.0
        } else {
            porcentajeStr.toDoubleOrNull() ?: 0.0
        }

        if (porcentaje < 0) {
            mostrarError("El porcentaje no puede ser negativo")
            return
        }

        // Mostrar el porcentaje aplicado
        tvPorcentajeAplicado.text = "$porcentaje%"

        // Calcular el precio final aplicando el porcentaje
        // Fórmula: Precio Final = Costo Total * (1 + Porcentaje/100)
        val precioFinal = costoTotal * (1 + porcentaje / 100)
        tvPrecioFinal.text = formatearMoneda(precioFinal)

        // Mostrar mensaje de éxito
        Toast.makeText(
            this,
            "Cálculo realizado exitosamente",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun limpiarCampos() {
        // Limpiar los campos de entrada
        etPrecio.text?.clear()
        etCostoAdicional.setText("$20,000")
        etPorcentaje.text?.clear()

        // Resetear los resultados
        tvPrecioBase.text = "$0"
        tvCostoAdicional.text = "$0"
        tvCostoTotal.text = "$0"
        tvPorcentajeAplicado.text = "0%"
        tvPrecioFinal.text = "$0"

        // Mostrar mensaje
        Toast.makeText(
            this,
            "Campos limpiados",
            Toast.LENGTH_SHORT
        ).show()
    }

    private fun mostrarError(mensaje: String) {
        Toast.makeText(this, mensaje, Toast.LENGTH_LONG).show()
    }

    private fun formatearMoneda(valor: Double): String {
        val formato = NumberFormat.getCurrencyInstance(Locale.forLanguageTag("es-CO"))
        return formato.format(valor)
    }

    private fun configurarFormatoPesos(editText: TextInputEditText) {
        editText.addTextChangedListener(object : TextWatcher {
            private var current = ""

            override fun beforeTextChanged(s: CharSequence?, start: Int, count: Int, after: Int) {}

            override fun onTextChanged(s: CharSequence?, start: Int, before: Int, count: Int) {}

            override fun afterTextChanged(s: Editable?) {
                if (s.toString() != current) {
                    editText.removeTextChangedListener(this)

                    // Limpiar el texto de caracteres no numéricos
                    val cleanString = s.toString().replace("[^\\d]".toRegex(), "")

                    if (cleanString.isNotEmpty()) {
                        try {
                            val parsed = cleanString.toLong()
                            val formatter = DecimalFormat("#,###")
                            val formatted = "$" + formatter.format(parsed)

                            current = formatted
                            editText.setText(formatted)
                            editText.setSelection(formatted.length)
                        } catch (e: NumberFormatException) {
                            // Si hay error, mantener el texto actual
                        }
                    } else {
                        current = ""
                    }

                    editText.addTextChangedListener(this)
                }
            }
        })
    }

    private fun obtenerValorNumerico(texto: String): Double {
        // Eliminar el símbolo $ y las comas para obtener el valor numérico
        val cleanString = texto.replace("[^\\d]".toRegex(), "")
        return if (cleanString.isNotEmpty()) {
            cleanString.toDoubleOrNull() ?: 0.0
        } else {
            0.0
        }
    }
}