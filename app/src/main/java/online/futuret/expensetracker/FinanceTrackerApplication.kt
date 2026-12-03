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
class FinanceTrackerApplication: Application()