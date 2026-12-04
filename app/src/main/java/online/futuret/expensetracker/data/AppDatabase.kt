package online.futuret.expensetracker.data

import androidx.room.Database
import androidx.room.RoomDatabase


@Database(entities = [TransactionEntity::class, CategoryEntity::class, WalletEntity::class],
    version = 2, exportSchema = false)
abstract class AppDatabase: RoomDatabase() {
    abstract fun transactionDao(): TransactionDao
    abstract fun categoryDao(): CategoryDao

    abstract fun walletDao(): WalletDao
}