package online.futuret.expensetracker.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface TransactionDao {
    @Insert
    suspend fun insert(transaction: TransactionEntity)

    @Update
    suspend fun update(transaction: TransactionEntity)

    @Delete
    suspend fun delete(transaction: TransactionEntity)

    @Query("SELECT * FROM transactions ORDER BY date DESC")
    fun getAll(): Flow<List<TransactionEntity>>

    @Query("SELECT * FROM transactions WHERE id = :id")
    suspend fun getById(id: Long): TransactionEntity?


    @Query("""
    SELECT COALESCE(SUM(CASE WHEN isExpense = 1 THEN -amount ELSE amount END), 0)
    FROM transactions
""")
    fun getTotalBalance(): Flow<Double>

    @Query("""
        SELECT COALESCE(SUM(amount), 0) FROM transactions
    WHERE isExpense = 0 AND strftime('%Y-%m', date / 1000, 'unixepoch') = :yearMonth
    """)
    fun getTotalIncomeForMonth(yearMonth: String): Flow<Double>

    @Query("""
        SELECT COALESCE(SUM(amount), 0) FROM transactions
    WHERE isExpense = 1 AND strftime('%Y-%m', date / 1000, 'unixepoch') = :yearMonth
    """)
    fun getTotalExpenseForMonth(yearMonth: String): Flow<Double>
}