package edu.iesam.billio.domain

interface ProductRepository {

    fun getProductList(): List<Product>
}