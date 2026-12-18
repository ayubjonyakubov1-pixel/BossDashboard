package com.bossdashboard.app.core.model

enum class StockMovementType { OPENING, PURCHASE, SALE, SALE_RETURN, WRITE_OFF, ADJUSTMENT }

data class StockMovement(
    val id: String,
    val businessId: String,
    val productId: String,
    val type: StockMovementType,
    /** Positive quantity adds stock; negative quantity removes stock. */
    val quantityDelta: Long,
    val occurredAtEpochMillis: Long
)
