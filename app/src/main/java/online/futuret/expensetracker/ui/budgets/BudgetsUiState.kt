package online.futuret.expensetracker.ui.budgets

import online.futuret.expensetracker.data.CategoryBudgetStatus
import online.futuret.expensetracker.data.CategoryEntity


data class BudgetFormState(
    val selectedCategoryId: Long? = null,
    val amountText: String = ""
)

data class BudgetsUiState(
    val categories: List<CategoryEntity> = emptyList(),
    val budgetStatuses: List<CategoryBudgetStatus> = emptyList(),
    val form: BudgetFormState = BudgetFormState()
)
