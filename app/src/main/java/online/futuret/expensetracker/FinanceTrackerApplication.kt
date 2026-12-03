package online.futuret.expensetracker

import android.app.Application
import androidx.room.Room
import androidx.room.RoomDatabase
import androidx.sqlite.db.SupportSQLiteDatabase
import dagger.hilt.android.HiltAndroidApp
import kotlinx.coroutines.CoroutineScope
import kotlinx.coroutines.Dispatchers
import kotlinx.coroutines.SupervisorJob
import kotlinx.coroutines.launch
import online.futuret.expensetracker.data.AppDatabase
import online.futuret.expensetracker.data.TransactionRepository
import online.futuret.expensetracker.data.defaultCategories


@HiltAndroidApp
class FinanceTrackerApplication: Application() {

    private val applicationScope = CoroutineScope(SupervisorJob() + Dispatchers.IO)

    private var instance: AppDatabase? = null
    val database: AppDatabase by lazy {
        Room.databaseBuilder(
            applicationContext,
            AppDatabase::class.java,
            "finance_tracker.db"
        )
            .fallbackToDestructiveMigration(true)
            .addCallback(object : RoomDatabase.Callback(){
                override fun onCreate(db: SupportSQLiteDatabase){
                    super.onCreate(db)
                    applicationScope.launch {
                        instance?.categoryDao()?.insertAll(defaultCategories())
                    }
                }
            })
            .build()
            .also { instance = it }
    }
    val repository: TransactionRepository by lazy {
        TransactionRepository(database.transactionDao())
    }
}