package com.example.suplementosdeportivosjt.ui.viewmodels

import android.app.Application
import androidx.lifecycle.AndroidViewModel
import androidx.lifecycle.LiveData
import androidx.lifecycle.viewModelScope
import com.example.suplementosdeportivosjt.data.entities.ProductEntity
import com.example.suplementosdeportivosjt.utils.DatabaseProvider
import kotlinx.coroutines.launch

class ProductViewModel(application: Application) : AndroidViewModel(application) {

    private val dao = DatabaseProvider.getDatabase(application).productDao()

    val allProducts: LiveData<List<ProductEntity>> = dao.getAllProducts()

    fun insert(product: ProductEntity) = viewModelScope.launch {
        dao.insertProduct(product)
    }

    fun update(product: ProductEntity) = viewModelScope.launch {
        dao.updateProduct(product)
    }

    fun delete(product: ProductEntity) = viewModelScope.launch {
        dao.deleteProduct(product)
    }

    suspend fun getById(id: Long): ProductEntity? {
        return dao.getProductById(id)
    }
}
