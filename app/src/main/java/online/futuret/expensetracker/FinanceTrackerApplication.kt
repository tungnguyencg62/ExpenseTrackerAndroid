package online.futuret.expensetracker

import android.app.Application
import androidx.room.Room
import online.futuret.expensetracker.data.AppDatabase
import online.futuret.expensetracker.data.TransactionRepository

class FinanceTrackerApplication: Application() {
    val database: AppDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "finance_tracker.db"
        )
            .fallbackToDestructiveMigration(true)
            .build()
    }
    val repository: TransactionRepository by lazy {
        TransactionRepository(database.transactionDao())
    }
}