package online.futuret.expensetracker

import android.app.Application
import androidx.room.Room
import online.futuret.expensetracker.data.AppDatabase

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
}