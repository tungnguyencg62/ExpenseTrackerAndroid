package online.futuret.expensetracker.ui.transactions

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import online.futuret.expensetracker.data.TransactionRepository

class TransactionsViewModel(private val repository: TransactionRepository) : ViewModel() {
    val transactions = repository.getAll()
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            emptyList()
        )
    fun onDeleteClick(id: Long){
        viewModelScope.launch {
            repository.delete(id)
        }
    }
}