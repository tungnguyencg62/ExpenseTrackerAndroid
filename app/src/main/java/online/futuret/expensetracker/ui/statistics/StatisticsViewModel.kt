package online.futuret.expensetracker.ui.statistics

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.stateIn
import online.futuret.expensetracker.data.TransactionRepository
import javax.inject.Inject


@HiltViewModel
class StatisticsViewModel @Inject constructor(
    private val repository: TransactionRepository
): ViewModel() {
    val categorySpending = repository.getExpenseByCategoryForMonth()
        .stateIn(viewModelScope, SharingStarted.WhileSubscribed(5000), emptyList())
}