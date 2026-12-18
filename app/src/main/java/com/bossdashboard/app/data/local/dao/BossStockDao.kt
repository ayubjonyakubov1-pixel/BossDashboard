package com.bossdashboard.app.data.local.dao

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.OnConflictStrategy
import androidx.room.Query
import androidx.room.Transaction
import com.bossdashboard.app.data.local.entity.*
import kotlinx.coroutines.flow.Flow

@Dao
interface BossStockDao {

    // BUSINESSES

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertBusiness(business: BusinessEntity)

    @Transaction
    suspend fun createBusinessBundle(
        business: BusinessEntity,
        member: BusinessMemberEntity,
        warehouse: WarehouseEntity
    ) {
        insertBusiness(business)
        insertMember(member)
        insertWarehouse(warehouse)
    }

    @Query("SELECT * FROM businesses ORDER BY createdAt")
    fun observeBusinesses(): Flow<List<BusinessEntity>>

    @Query("SELECT * FROM businesses WHERE id = :businessId LIMIT 1")
    suspend fun getBusiness(businessId: String): BusinessEntity?

    // MEMBERS

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertMember(member: BusinessMemberEntity)

    @Query("""
        SELECT * FROM business_members
        WHERE businessId = :businessId AND isActive = 1
    """)
    fun observeMembers(businessId: String): Flow<List<BusinessMemberEntity>>

    // CATEGORIES

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertCategory(category: CategoryEntity)

    @Query("""
        SELECT * FROM categories
        WHERE businessId = :businessId
        ORDER BY name
    """)
    fun observeCategories(businessId: String): Flow<List<CategoryEntity>>

    // PRODUCTS

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertProduct(product: ProductEntity)

    @Query("""
        SELECT * FROM products
        WHERE businessId = :businessId AND isActive = 1
        ORDER BY name
    """)
    fun observeProducts(businessId: String): Flow<List<ProductEntity>>

    @Query("""
        SELECT * FROM products
        WHERE businessId = :businessId AND id = :productId
        LIMIT 1
    """)
    suspend fun getProduct(
        businessId: String,
        productId: String
    ): ProductEntity?

    // WAREHOUSES

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertWarehouse(warehouse: WarehouseEntity)

    @Query("""
        SELECT * FROM warehouses
        WHERE businessId = :businessId
        ORDER BY name
    """)
    fun observeWarehouses(businessId: String): Flow<List<WarehouseEntity>>

    // INVENTORY

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertStockMovement(movement: StockMovementEntity)

    @Query("""
        SELECT COALESCE(SUM(
            CASE
                WHEN movementType IN ('IN', 'RETURN_IN') THEN quantityMilli
                WHEN movementType IN ('OUT', 'RETURN_OUT') THEN -quantityMilli
                ELSE quantityMilli
            END
        ), 0)
        FROM stock_movements
        WHERE businessId = :businessId
          AND productId = :productId
          AND warehouseId = :warehouseId
    """)
    suspend fun getStockQuantity(
        businessId: String,
        productId: String,
        warehouseId: String
    ): Long

    @Query("""
        SELECT * FROM stock_movements
        WHERE businessId = :businessId
        ORDER BY createdAt DESC
    """)
    fun observeStockMovements(
        businessId: String
    ): Flow<List<StockMovementEntity>>

    // SALES

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertSale(sale: SaleEntity)

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertSaleItems(items: List<SaleItemEntity>)

    @Query("""
        SELECT * FROM sales
        WHERE businessId = :businessId
        ORDER BY createdAt DESC
    """)
    fun observeSales(businessId: String): Flow<List<SaleEntity>>

    @Query("""
        SELECT * FROM sale_items
        WHERE businessId = :businessId AND saleId = :saleId
    """)
    suspend fun getSaleItems(
        businessId: String,
        saleId: String
    ): List<SaleItemEntity>

    // PAYMENTS

    @Insert(onConflict = OnConflictStrategy.ABORT)
    suspend fun insertPayment(payment: PaymentEntity)

    @Query("""
        SELECT * FROM payments
        WHERE businessId = :businessId AND saleId = :saleId
        ORDER BY createdAt
    """)
    fun observePayments(
        businessId: String,
        saleId: String
    ): Flow<List<PaymentEntity>>

    @Query("""
        SELECT COALESCE(SUM(amountMinor), 0)
        FROM payments
        WHERE businessId = :businessId AND saleId = :saleId
    """)
    suspend fun getPaidAmount(
        businessId: String,
        saleId: String
    ): Long
}
