package com.bossdashboard.app.core.model

data class Business(
    val id: String,
    val name: String,
    val defaultCurrency: CurrencyCode,
    val createdAtEpochMillis: Long
)
