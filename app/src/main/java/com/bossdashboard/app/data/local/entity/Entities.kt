package com.bossdashboard.app.data.local.entity

import androidx.room.Entity
import androidx.room.Index
import androidx.room.PrimaryKey

@Entity(tableName = "businesses")
data class BusinessEntity(
    @PrimaryKey val id: String,
    val ownerId: String,
    val name: String,
    val currencyCode: String = "UZS",
    val countryCode: String = "UZ",
    val createdAt: Long,
    val updatedAt: Long
)

@Entity(
    tableName = "business_members",
    indices = [
        Index(value = ["businessId"]),
        Index(value = ["userId", "businessId"], unique = true)
    ]
)
data class BusinessMemberEntity(
    @PrimaryKey val id: String,
    val businessId: String,
    val userId: String,
    val role: String = "Owner",
    val isActive: Boolean = true,
    val createdAt: Long
)

@Entity(
    tableName = "categories",
    indices = [
        Index(value = ["businessId"]),
        Index(value = ["businessId", "name"], unique = true)
    ]
)
data class CategoryEntity(
    @PrimaryKey val id: String,
    val businessId: String,
    val name: String,
    val createdAt: Long,
    val updatedAt: Long
)

@Entity(
    tableName = "products",
    indices = [
        Index(value = ["businessId"]),
        Index(value = ["businessId", "sku"], unique = true),
        Index(value = ["businessId", "barcode"])
    ]
)
data class ProductEntity(
    @PrimaryKey val id: String,
    val businessId: String,
    val categoryId: String? = null,
    val name: String,
    val sku: String? = null,
    val barcode: String? = null,
    val purchasePriceMinor: Long,
    val sellingPriceMinor: Long,
    val currencyCode: String = "UZS",
    val isActive: Boolean = true,
    val createdAt: Long,
    val updatedAt: Long,
    val version: Int = 1,
    val syncStatus: String = "Pending"
)

@Entity(
    tableName = "warehouses",
    indices = [
        Index(value = ["businessId"]),
        Index(value = ["businessId", "name"], unique = true)
    ]
)
data class WarehouseEntity(
    @PrimaryKey val id: String,
    val businessId: String,
    val name: String,
    val isDefault: Boolean = false,
    val createdAt: Long
)

@Entity(
    tableName = "stock_movements",
    indices = [
        Index(value = ["businessId"]),
        Index(value = ["productId"]),
        Index(value = ["warehouseId"]),
        Index(value = ["businessId", "createdAt"])
    ]
)
data class StockMovementEntity(
    @PrimaryKey val id: String,
    val businessId: String,
    val productId: String,
    val warehouseId: String,
    val movementType: String,
    val quantityMilli: Long,
    val unitCostMinor: Long,
    val sourceType: String,
    val sourceId: String?,
    val note: String? = null,
    val createdAt: Long,
    val syncStatus: String = "Pending"
)

@Entity(
    tableName = "sales",
    indices = [
        Index(value = ["businessId"]),
        Index(value = ["businessId", "createdAt"]),
        Index(value = ["businessId", "saleNumber"], unique = true)
    ]
)
data class SaleEntity(
    @PrimaryKey val id: String,
    val businessId: String,
    val deviceId: String,
    val saleNumber: String,
    val status: String = "Completed",
    val currencyCode: String = "UZS",
    val subtotalMinor: Long,
    val discountMinor: Long = 0,
    val totalMinor: Long,
    val createdAt: Long,
    val updatedAt: Long,
    val version: Int = 1,
    val syncStatus: String = "Pending"
)

@Entity(
    tableName = "sale_items",
    indices = [
        Index(value = ["businessId"]),
        Index(value = ["saleId"]),
        Index(value = ["productId"])
    ]
)
data class SaleItemEntity(
    @PrimaryKey val id: String,
    val businessId: String,
    val saleId: String,
    val productId: String,
    val productName: String,
    val quantityMilli: Long,
    val unitPriceMinor: Long,
    val totalMinor: Long
)

@Entity(
    tableName = "payments",
    indices = [
        Index(value = ["businessId"]),
        Index(value = ["saleId"]),
        Index(value = ["businessId", "createdAt"])
    ]
)
data class PaymentEntity(
    @PrimaryKey val id: String,
    val businessId: String,
    val saleId: String,
    val amountMinor: Long,
    val currencyCode: String = "UZS",
    val paymentMethod: String,
    val createdAt: Long,
    val syncStatus: String = "Pending"
)
