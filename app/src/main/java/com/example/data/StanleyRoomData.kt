package com.example.data

import android.content.Context
import androidx.room.*
import kotlinx.coroutines.flow.Flow

@Entity(tableName = "registered_stanleys")
data class RegisteredStanleyEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val productName: String,
    val size: String,
    val colorName: String,
    val colorHex: String,
    val serialNumber: String,
    val dateRegistered: Long = System.currentTimeMillis(),
    val isEngraved: Boolean = false,
    val customText: String = "",
    val nickname: String = "My Stanley"
)

@Entity(tableName = "saved_designs")
data class SavedDesignEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val designTitle: String,
    val productName: String,
    val size: String,
    val colorName: String,
    val colorHex: String,
    val text: String,
    val graphicType: String,
    val bootColorName: String,
    val strawTopper: String,
    val dateCreated: Long = System.currentTimeMillis()
)

@Entity(tableName = "cart_items")
data class CartItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val productId: String,
    val productName: String,
    val size: String,
    val colorName: String,
    val colorHex: String,
    val engravingText: String = "",
    val graphicType: String = "None",
    val bootColorName: String = "",
    val strawTopper: String = "Standard",
    val price: Double,
    val quantity: Int = 1,
    val isGiftWrapped: Boolean = false,
    val giftMessage: String = ""
)

@Entity(tableName = "wishlist_items")
data class WishlistItemEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val productId: String,
    val productName: String,
    val size: String,
    val colorName: String,
    val colorHex: String,
    val price: Double,
    val isBackInStockAlert: Boolean = true
)

@Entity(tableName = "hydration_logs")
data class HydrationLogEntity(
    @PrimaryKey(autoGenerate = true) val id: Long = 0,
    val amountMl: Int,
    val timestamp: Long = System.currentTimeMillis(),
    val dateString: String
)

@Dao
interface StanleyDao {
    @Query("SELECT * FROM registered_stanleys ORDER BY dateRegistered DESC")
    fun getAllRegistered(): Flow<List<RegisteredStanleyEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertRegistered(stanley: RegisteredStanleyEntity)

    @Delete
    suspend fun deleteRegistered(stanley: RegisteredStanleyEntity)

    @Query("SELECT * FROM saved_designs ORDER BY dateCreated DESC")
    fun getAllSavedDesigns(): Flow<List<SavedDesignEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertDesign(design: SavedDesignEntity)

    @Delete
    suspend fun deleteDesign(design: SavedDesignEntity)

    @Query("SELECT * FROM cart_items ORDER BY id DESC")
    fun getCartItems(): Flow<List<CartItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertCartItem(item: CartItemEntity)

    @Query("DELETE FROM cart_items WHERE id = :id")
    suspend fun deleteCartItem(id: Long)

    @Query("DELETE FROM cart_items")
    suspend fun clearCart()

    @Query("SELECT * FROM wishlist_items ORDER BY id DESC")
    fun getWishlistItems(): Flow<List<WishlistItemEntity>>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertWishlistItem(item: WishlistItemEntity)

    @Query("DELETE FROM wishlist_items WHERE productId = :productId")
    suspend fun deleteWishlistByProductId(productId: String)

    @Query("SELECT * FROM hydration_logs WHERE dateString = :date ORDER BY timestamp DESC")
    fun getHydrationLogsForDate(date: String): Flow<List<HydrationLogEntity>>

    @Query("SELECT SUM(amountMl) FROM hydration_logs WHERE dateString = :date")
    fun getTotalHydrationForDate(date: String): Flow<Int?>

    @Insert(onConflict = OnConflictStrategy.REPLACE)
    suspend fun insertHydrationLog(log: HydrationLogEntity)
}

@Database(
    entities = [
        RegisteredStanleyEntity::class,
        SavedDesignEntity::class,
        CartItemEntity::class,
        WishlistItemEntity::class,
        HydrationLogEntity::class
    ],
    version = 1,
    exportSchema = false
)
abstract class StanleyDatabase : RoomDatabase() {
    abstract fun stanleyDao(): StanleyDao

    companion object {
        @Volatile
        private var INSTANCE: StanleyDatabase? = null

        fun getDatabase(context: Context): StanleyDatabase {
            return INSTANCE ?: synchronized(this) {
                val instance = Room.databaseBuilder(
                    context.applicationContext,
                    StanleyDatabase::class.java,
                    "stanley_database"
                ).fallbackToDestructiveMigration().build()
                INSTANCE = instance
                instance
            }
        }
    }
}
