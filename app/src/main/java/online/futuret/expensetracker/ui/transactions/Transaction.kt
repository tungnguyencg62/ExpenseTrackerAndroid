package online.futuret.expensetracker.ui.transactions

data class Transaction(
    val id: Long,
    val title: String,
    val category: String,
    val date: String,
    val amount: String,     // đã format sẵn, ví dụ "50.000đ"
    val isExpense: Boolean
)
