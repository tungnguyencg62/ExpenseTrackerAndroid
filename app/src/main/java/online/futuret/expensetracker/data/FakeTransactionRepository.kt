package online.futuret.expensetracker.data

import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import online.futuret.expensetracker.ui.transactions.Transaction

object FakeTransactionRepository {
    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())
    val transactions = _transactions.asStateFlow()

    fun add(transaction: Transaction){
        _transactions.update { current -> current + transaction }
    }
}