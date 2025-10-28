package com.example.suplementosdeportivosjt.data.dao

import androidx.lifecycle.LiveData
import androidx.room.*
import com.example.suplementosdeportivosjt.data.entities.ProductEntity

@Dao
interface ProductDao {

    @Query("SELECT * FROM productos ORDER BY id DESC")
    fun getAllProducts(): LiveData<List<ProductEntity>>

    @Query("SELECT * FROM productos WHERE id = :id LIMIT 1")
    suspend fun getProductById(id: Long): ProductEntity?

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertProduct(product: ProductEntity)

    @Update
    suspend fun updateProduct(product: ProductEntity)

    @Delete
    suspend fun deleteProduct(product: ProductEntity)
}
