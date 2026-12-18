package com.bossdashboard.app.core.model

/**
 * Monetary values are stored in minor units (e.g. tiyin/cents).
 * Never use Float or Double for persisted financial values.
 */
enum class CurrencyCode(val fractionDigits: Int) {
    UZS(2), USD(2), EUR(2)
}

data class Money(
    val minorUnits: Long,
    val currency: CurrencyCode
)
