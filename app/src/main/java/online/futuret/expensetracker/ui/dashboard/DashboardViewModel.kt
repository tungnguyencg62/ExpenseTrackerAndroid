package online.futuret.expensetracker.ui.dashboard

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import online.futuret.expensetracker.data.TransactionRepository
import javax.inject.Inject

@HiltViewModel
class DashboardViewModel @Inject constructor(
    private val repository: TransactionRepository
): ViewModel() {
    val uiState = combine(
        repository.getTotalBalance(),
        repository.getTotalIncomeForMonth(),
        repository.getTotalExpenseForMonth()
    ){ totalBalance, totalIncome, totalExpense ->
        DashboardUiState(
            totalBalance = totalBalance,
            totalIncomeThisMonth = totalIncome,
            totalExpenseThisMonth = totalExpense
        )
    }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            DashboardUiState()
        )
}