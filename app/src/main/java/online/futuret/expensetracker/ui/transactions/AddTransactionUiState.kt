package online.futuret.expensetracker.ui.transactions

data class AddTransactionUiState(
    val amount: String = "",
    val note: String = "",
    val isExpense: Boolean = true,
    val hasAttemptedSave: Boolean = false,

){
    val isAmountValid: Boolean
        get() = amount.isNotBlank() && amount.toDoubleOrNull() != null
}
