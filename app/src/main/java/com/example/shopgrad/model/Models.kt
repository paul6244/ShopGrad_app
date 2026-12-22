package com.example.shopgrad.model

import kotlinx.serialization.Serializable

@Serializable
data class Category(
    val id: String,
    val name: String,
    val image: String,
    val description: String,
    val itemCount: Int = 0
)

@Serializable
data class Product(
    val id: Int,
    val name: String,
    val price: Double,
    val originalPrice: Double? = null,
    val image: String,
    val category: String,
    val description: String = "",
    val rating: Float = 4.8f,
    val reviewsCount: Int = 42,
    val inStock: Boolean = true
)

@Serializable
data class CartItem(
    val product: Product,
    val quantity: Int = 1
)

enum class OrderStatus(val displayName: String) {
    PROCESSING("Processing"),
    SHIPPED("Shipped"),
    DELIVERED("Delivered"),
    CANCELLED("Cancelled")
}

@Serializable
data class ShippingAddress(
    val fullName: String = "",
    val address: String = "",
    val city: String = "",
    val state: String = "",
    val zipCode: String = "",
    val country: String = "Ghana",
    val phone: String = ""
)

@Serializable
data class Order(
    val id: String,
    val date: String,
    val status: OrderStatus,
    val total: Double,
    val itemsCount: Int,
    val items: List<CartItem> = emptyList(),
    val shippingAddress: ShippingAddress? = null
)

@Serializable
data class User(
    val id: String,
    val name: String,
    val email: String,
    val phone: String? = null,
    val twoFactorEnabled: Boolean = false
)
