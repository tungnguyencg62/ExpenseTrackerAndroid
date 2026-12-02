package online.futuret.expensetracker.ui.addtransaction

data class AddTransactionUiState(
    val amount: String = "",
    val note: String = "",
    val isExpense: Boolean = true,
    val hasAttemptedSave: Boolean = false,
    val saveStatus: SaveStatus = SaveStatus.Idle,
    val editingId: Long? = null
){
    val isAmountValid: Boolean
        get() = amount.isNotBlank() && amount.toDoubleOrNull() != null
}