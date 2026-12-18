package com.bossdashboard.app.data.repository

import com.bossdashboard.app.data.local.dao.BossStockDao
import com.bossdashboard.app.data.local.entity.BusinessEntity
import com.bossdashboard.app.data.local.entity.BusinessMemberEntity
import com.bossdashboard.app.data.local.entity.WarehouseEntity
import kotlinx.coroutines.flow.Flow
import java.util.UUID

class BusinessRepository(
    private val dao: BossStockDao
) {
    fun observeBusinesses(): Flow<List<BusinessEntity>> {
        return dao.observeBusinesses()
    }

    suspend fun createBusiness(
        ownerId: String,
        name: String,
        currencyCode: String = "UZS",
        countryCode: String = "UZ"
    ): String {
        require(ownerId.isNotBlank()) {
            "Owner ID is required"
        }

        require(name.isNotBlank()) {
            "Business name is required"
        }

        require(currencyCode in setOf("UZS", "USD", "EUR")) {
            "Unsupported currency"
        }

        val now = System.currentTimeMillis()
        val businessId = UUID.randomUUID().toString()

        val business = BusinessEntity(
            id = businessId,
            ownerId = ownerId,
            name = name.trim(),
            currencyCode = currencyCode,
            countryCode = countryCode,
            createdAt = now,
            updatedAt = now
        )

        val owner = BusinessMemberEntity(
            id = UUID.randomUUID().toString(),
            businessId = businessId,
            userId = ownerId,
            role = "Owner",
            createdAt = now
        )

        val warehouse = WarehouseEntity(
            id = UUID.randomUUID().toString(),
            businessId = businessId,
            name = "Main warehouse",
            isDefault = true,
            createdAt = now
        )

        dao.createBusinessBundle(
            business = business,
            member = owner,
            warehouse = warehouse
        )

        return businessId
    }

    suspend fun getBusiness(id: String): BusinessEntity? {
        return dao.getBusiness(id)
    }
}
