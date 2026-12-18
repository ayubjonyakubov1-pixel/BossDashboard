package com.bossdashboard.app.core.model

enum class SaleStatus { DRAFT, COMPLETED, PARTIALLY_PAID, PAID, VOIDED, REFUNDED }

data class Sale(
    val id: String,
    val businessId: String,
    val customerId: String?,
    val total: Money,
    val status: SaleStatus,
    val occurredAtEpochMillis: Long
)
