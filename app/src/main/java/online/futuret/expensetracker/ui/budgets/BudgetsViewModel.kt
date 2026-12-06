package online.futuret.expensetracker.ui.budgets

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import online.futuret.expensetracker.data.BudgetRepository
import online.futuret.expensetracker.data.CategoryRepository
import javax.inject.Inject


@HiltViewModel
class BudgetsViewModel @Inject constructor(
    private val budgetRepository: BudgetRepository,
    private val categoryRepository: CategoryRepository
) : ViewModel() {

    private val _form = MutableStateFlow(BudgetFormState())

    val uiState = combine(
        categoryRepository.getAll(),
        budgetRepository.getBudgetStatusForCurrentMonth(),
        _form
    ) { categories, statuses, form ->
        BudgetsUiState(
            categories = categories,
            budgetStatuses = statuses,
            form = form
        )
    }.stateIn(
        viewModelScope,
        SharingStarted.WhileSubscribed(5000),
        BudgetsUiState()
    )

    fun onCategorySelected(categoryId: Long) {
        _form.update { it.copy(selectedCategoryId = categoryId) }
    }

    fun onAmountChange(amount: String) {
        if (amount.isEmpty() || amount.all { it.isDigit() }) {
            _form.update { it.copy(amountText = amount) }
        }
    }

    fun onSaveBudgetClick(){
        val form = _form.value
        val categoryId = form.selectedCategoryId ?: return
        val amount = form.amountText.toDoubleOrNull() ?: return
        viewModelScope.launch {
            budgetRepository.setBudget(categoryId, amount)
            _form.value = BudgetFormState()
        }
    }
}

