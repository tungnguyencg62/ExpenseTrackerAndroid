package online.futuret.expensetracker.data

import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.Flow
import kotlinx.coroutines.flow.map
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import javax.inject.Inject



class TransactionRepository @Inject constructor(
    private val dao: TransactionDao
) {

    fun getAll() = dao.getAll().map { entities -> entities.map { it.toTransaction() } }

    suspend fun add(amount: Double,note: String, isExpense: Boolean){
        dao.insert(
            TransactionEntity(
                amount = amount,
                note = note,
                isExpense = isExpense,
                date = System.currentTimeMillis(),

            )
        )
    }

    suspend fun update(id: Long,amount: Double,note: String,isExpense: Boolean){
        val existing = dao.getById(id) ?: return
        dao.update(existing.copy(
            amount = amount,
            note = note,
            isExpense = isExpense
        ))
    }

    suspend fun delete(id: Long){
        val existing = dao.getById(id) ?: return
        dao.delete(existing)
    }

    suspend fun getById(id: Long) = dao.getById(id)

    fun getTotalBalance() = dao.getTotalBalance()

    fun getTotalIncomeForMonth(): Flow<Double> {
        val yearMonth = SimpleDateFormat("yyyy-MM", Locale.getDefault()).format(Date())
        return dao.getTotalIncomeForMonth(yearMonth)
    }

    fun getTotalExpenseForMonth() : Flow<Double> {
        val yearMonth = SimpleDateFormat("yyyy-MM", Locale.getDefault()).format(Date())
        return dao.getTotalExpenseForMonth(yearMonth)
    }

    fun getExpenseByCategoryForMonth(): Flow<List<CategorySpending>>{
        val yearMonth = SimpleDateFormat("yyyy-MM", Locale.getDefault()).format(Date())
        return dao.getExpenseByCategoryForMonth(yearMonth)
    }

}
















