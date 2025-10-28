package com.example.suplementosdeportivosjt.ui.product

import android.os.Bundle
import android.widget.Button
import android.widget.EditText
import androidx.appcompat.app.AppCompatActivity
import com.example.suplementosdeportivosjt.R

class ProductDetailActivity : AppCompatActivity() {

    private lateinit var etProductName: EditText
    private lateinit var etProductPrice: EditText
    private lateinit var btnSave: Button
    private lateinit var btnDelete: Button

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_product_detail)

        etProductName = findViewById(R.id.etProductName)
        etProductPrice = findViewById(R.id.etProductPrice)
        btnSave = findViewById(R.id.btnSave)
        btnDelete = findViewById(R.id.btnDelete)

        // 🔹 Recibir los datos del intent
        val productId = intent.getLongExtra("productId", -1L)
        val productName = intent.getStringExtra("productName")
        val productPrice = intent.getDoubleExtra("productPrice", 0.0)

        // Mostrar los datos en los campos
        etProductName.setText(productName ?: "")
        etProductPrice.setText(productPrice.toString())

        // Botón Guardar (ejemplo)
        btnSave.setOnClickListener {
            android.widget.Toast.makeText(this, "Producto guardado", android.widget.Toast.LENGTH_SHORT).show()
        }

        // Botón Eliminar (ejemplo)
        btnDelete.setOnClickListener {
            android.widget.Toast.makeText(this, "Producto eliminado", android.widget.Toast.LENGTH_SHORT).show()
        }
    }
}
