package com.bossdashboard.app.data.local

import android.content.Context
import androidx.room.Database
import androidx.room.Room
import androidx.room.RoomDatabase
import com.bossdashboard.app.data.local.dao.BossStockDao
import com.bossdashboard.app.data.local.entity.*

@Database(
    entities = [
        BusinessEntity::class,
        BusinessMemberEntity::class,
        CategoryEntity::class,
        ProductEntity::class,
        WarehouseEntity::class,
        StockMovementEntity::class,
        SaleEntity::class,
        SaleItemEntity::class,
        PaymentEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class BossStockDatabase : RoomDatabase() {

    abstract fun bossStockDao(): BossStockDao

    companion object {
        @Volatile
        private var INSTANCE: BossStockDatabase? = null

        fun getInstance(context: Context): BossStockDatabase {
            return INSTANCE ?: synchronized(this) {
                INSTANCE ?: Room.databaseBuilder(
                    context.applicationContext,
                    BossStockDatabase::class.java,
                    "bossstock.db"
                )
                    .build()
                    .also { INSTANCE = it }
            }
        }
    }
}
