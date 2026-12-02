package online.futuret.expensetracker.ui.transactions

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import online.futuret.expensetracker.data.TransactionRepository

class TransactionsViewModel(repository: TransactionRepository) : ViewModel() {
    val transactions = repository.getAll()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )
}