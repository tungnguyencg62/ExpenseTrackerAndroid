package online.futuret.expensetracker.di

import androidx.lifecycle.ViewModel
import androidx.lifecycle.ViewModelProvider
import online.futuret.expensetracker.data.TransactionRepository
import online.futuret.expensetracker.ui.addtransaction.AddTransactionViewModel
import online.futuret.expensetracker.ui.transactions.TransactionsViewModel
import kotlin.jvm.java

class ViewModelFactory(
    private val repository: TransactionRepository,
    private val transactionId: Long? = null
): ViewModelProvider.Factory {
    @Suppress("UNCHECKED_CAST")
    override fun <T : ViewModel> create(modelClass: Class<T>): T {
        return when(modelClass){
            AddTransactionViewModel::class.java -> AddTransactionViewModel(repository, transactionId) as T
            TransactionsViewModel::class.java -> TransactionsViewModel(repository) as T
            else -> throw IllegalArgumentException("Unknown ViewModel class: ${modelClass.name}")
        }
    }
}