
package com.example.depuracion

import android.os.Bundle
import android.util.Log
import android.widget.Button
import android.widget.EditText
import android.widget.TextView
import androidx.activity.enableEdgeToEdge
import androidx.appcompat.app.AppCompatActivity
import androidx.core.view.ViewCompat
import androidx.core.view.WindowInsetsCompat
import java.util.Locale

class MainActivity : AppCompatActivity() {

    private val TAG = "DepuracionApp"

    private lateinit var etCantidad: EditText
    private lateinit var etPrecio: EditText

    private lateinit var tvSubtotal: TextView
    private lateinit var tvDescuento: TextView
    private lateinit var tvTotal: TextView
    private lateinit var tvEstado: TextView
    private lateinit var tvMemoria: TextView

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)

        enableEdgeToEdge()
        setContentView(R.layout.activity_main)

        ViewCompat.setOnApplyWindowInsetsListener(
            findViewById(R.id.main)
        ) { v, insets ->

            val systemBars = insets.getInsets(
                WindowInsetsCompat.Type.systemBars()
            )

            v.setPadding(
                systemBars.left,
                systemBars.top,
                systemBars.right,
                systemBars.bottom
            )

            insets
        }

        // Conectar componentes de la interfaz
        etCantidad = findViewById(R.id.etCantidad)
        etPrecio = findViewById(R.id.etPrecio)

        tvSubtotal = findViewById(R.id.tvSubtotal)
        tvDescuento = findViewById(R.id.tvDescuento)
        tvTotal = findViewById(R.id.tvTotal)
        tvEstado = findViewById(R.id.tvEstado)
        tvMemoria = findViewById(R.id.tvMemoria)

        val btnCalcular = findViewById<Button>(R.id.btnCalcular)
        val btnLimpiar = findViewById<Button>(R.id.btnLimpiar)
        val btnMemoria = findViewById<Button>(R.id.btnMemoria)

        btnCalcular.setOnClickListener {
            calcularCompra()
        }

        btnLimpiar.setOnClickListener {
            limpiarDatos()
        }

        btnMemoria.setOnClickListener {
            verificarMemoria()
        }

        Log.d(TAG, "Aplicacion iniciada correctamente")
    }

    // CALCULAR COMPRA
    private fun calcularCompra() {

        val textoCantidad = etCantidad.text.toString().trim()
        val textoPrecio = etPrecio.text.toString().trim()
            .replace(',', '.')

        if (textoCantidad.isEmpty()) {
            etCantidad.error = "Ingrese la cantidad"
            return
        }

        if (textoPrecio.isEmpty()) {
            etPrecio.error = "Ingrese el precio"
            return
        }

        val cantidad = textoCantidad.toIntOrNull()
        val precio = textoPrecio.toDoubleOrNull()

        if (cantidad == null || cantidad <= 0) {
            etCantidad.error = "Cantidad no valida"
            Log.e(TAG, "Error en la cantidad")
            return
        }

        if (precio == null || !precio.isFinite() || precio <= 0) {
            etPrecio.error = "Precio no valido"
            Log.e(TAG, "Error en el precio")
            return
        }

        // PASO 1: calcular subtotal
        val subtotal = cantidad * precio

        // PASO 2: determinar porcentaje de descuento
        val porcentajeDescuento = if (cantidad >= 5) {
            0.10
        } else {
            0.0
        }

        // PASO 3: calcular descuento
        val descuento = subtotal * porcentajeDescuento

        // PASO 4: calcular total
        val total = subtotal - descuento

        // Depuración en tiempo de ejecución

        Log.d(TAG, "Cantidad: $cantidad")
        Log.d(TAG, "Precio: $precio")
        Log.d(TAG, "Subtotal: $subtotal")
        Log.d(TAG, "Descuento: $descuento")
        Log.d(TAG, "Total: $total")

        // Mostrar resultados
        tvSubtotal.text = formatoMoneda(subtotal)
        tvDescuento.text = formatoMoneda(descuento)
        tvTotal.text = formatoMoneda(total)

        tvEstado.text = "Calculo realizado correctamente"

        Log.i(TAG, "Calculo finalizado correctamente")
    }
    // Formato de moneda
    private fun formatoMoneda(valor: Double): String {
        return String.format(Locale.US, "C$ %.2f", valor)
    }
    // Limpiar campos
    private fun limpiarDatos() {

        etCantidad.text.clear()
        etPrecio.text.clear()

        tvSubtotal.text = "C$ 0.00"
        tvDescuento.text = "C$ 0.00"
        tvTotal.text = "C$ 0.00"

        tvEstado.text = "Esperando datos..."
        tvMemoria.text = "Memoria sin consultar"

        Log.d(TAG, "Formulario limpiado")
    }

    // Mirar como va la memoria

    private fun verificarMemoria() {

        val runtime = Runtime.getRuntime()

        val memoriaTotal = runtime.totalMemory()
        val memoriaLibre = runtime.freeMemory()

        val memoriaUtilizada = memoriaTotal - memoriaLibre

        val memoriaMB = memoriaUtilizada / (1024.0 * 1024.0)

        tvMemoria.text = String.format(
            Locale.US,
            "Heap Java utilizado: %.2f MB",
            memoriaMB
        )

        Log.d(TAG, "Memoria total: $memoriaTotal")
        Log.d(TAG, "Memoria libre: $memoriaLibre")
        Log.d(TAG, "Memoria utilizada: $memoriaUtilizada")

        Log.i(TAG, "Consulta de memoria completada")
    }
}
