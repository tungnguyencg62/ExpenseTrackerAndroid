package online.futuret.expensetracker.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import online.futuret.expensetracker.ui.transactions.Transaction
import kotlin.time.Duration.Companion.milliseconds

object FakeTransactionRepository {
    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())
    val transactions = _transactions.asStateFlow()

    suspend fun add(transaction: Transaction){
        delay(3000.milliseconds)
        _transactions.update { current -> current + transaction }
    }
}