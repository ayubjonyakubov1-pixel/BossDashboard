package com.bossdashboard.app.core.model

data class Product(
    val id: String,
    val businessId: String,
    val name: String,
    val sku: String?,
    val categoryId: String?,
    val purchasePrice: Money,
    val sellingPrice: Money,
    val minimumStock: Long,
    val createdAtEpochMillis: Long,
    val updatedAtEpochMillis: Long
)
