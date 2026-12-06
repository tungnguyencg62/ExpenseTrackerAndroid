package online.futuret.expensetracker.data

import androidx.room.Dao
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow

@Dao
interface BudgetDao {
    @Insert
    suspend fun insert(budget: BudgetEntity)

    @Update
    suspend fun update(budget: BudgetEntity)

    @Query("SELECT * FROM budgets WHERE categoryId = :categoryId")
    suspend fun getByCategoryId(categoryId: Long): BudgetEntity?

    @Query(
        """
        SELECT
            categories.id AS categoryId,
            categories.name AS categoryName,
            budgets.limitAmount AS limitAmount,
            COALESCE((
                SELECT SUM(t.amount)
                FROM transactions t
                WHERE t.categoryId = categories.id
                  AND t.isExpense = 1
                  AND strftime('%Y-%m', t.date / 1000, 'unixepoch') = :yearMonth
            ), 0) AS spentAmount
        FROM categories
        INNER JOIN budgets ON budgets.categoryId = categories.id
        ORDER BY categories.name ASC
        """
    )
    fun getBudgetStatusForMonth(yearMonth: String): Flow<List<CategoryBudgetStatus>>

}