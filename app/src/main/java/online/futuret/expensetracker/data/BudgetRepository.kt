package online.futuret.expensetracker.data

import kotlinx.coroutines.flow.Flow
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject

class BudgetRepository @Inject constructor(
    private val budgetDao: BudgetDao
) {

    fun getBudgetStatusForCurrentMonth(): Flow<List<CategoryBudgetStatus>> {
        val yearMonth = SimpleDateFormat("yyyy-MM", Locale.getDefault()).format(Date())
        return budgetDao.getBudgetStatusForMonth(yearMonth)
    }

    suspend fun setBudget(categoryId: Long, limitAmount: Double){
        val existing = budgetDao.getByCategoryId(categoryId)
        if (existing != null) {
            budgetDao.update(existing.copy(limitAmount = limitAmount))
        } else {
            budgetDao.insert(BudgetEntity(categoryId = categoryId, limitAmount = limitAmount))
        }
    }
}