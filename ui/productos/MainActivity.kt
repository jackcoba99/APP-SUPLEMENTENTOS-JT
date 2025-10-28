package com.example.suplementosdeportivosjt.ui.productos

import android.os.Bundle
import androidx.appcompat.app.AppCompatActivity
import androidx.lifecycle.lifecycleScope
import androidx.room.Room
import com.example.suplementosdeportivosjt.R
import com.example.suplementosdeportivosjt.data.AppDatabase
import com.example.suplementosdeportivosjt.data.entities.ProductEntity
import com.google.android.gms.ads.MobileAds
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.launch
import kotlinx.coroutines.withContext

class MainActivity : AppCompatActivity() {

    private lateinit var db: AppDatabase

    override fun onCreate(savedInstanceState: Bundle?) {
        super.onCreate(savedInstanceState)
        setContentView(R.layout.activity_main)

        // Inicializa AdMob
        MobileAds.initialize(this) { initializationStatus -> }

        // Inicializa la base de datos
        db = Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "mi_base_de_datos"
        ).build()

        // Guardar un producto y luego leer todos
        lifecycleScope.launch {
            val nuevoProducto = ProductEntity(nombre = "Proteína Whey", precio = 120.0)
            // Inserta producto en IO
            withContext(Dispatchers.IO) {
                db.productDao().insertProduct(nuevoProducto)
            }

            // Leer todos los productos desde la base de datos
            db.productDao().getAllProducts().observe(this@MainActivity) { lista ->
                lista.forEach { producto ->
                    println("Producto: ${producto.nombre}, Precio: ${producto.precio}")
                }
            }
        }
    }
}
