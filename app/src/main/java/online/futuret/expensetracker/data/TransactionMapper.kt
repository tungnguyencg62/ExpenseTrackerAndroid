package online.futuret.expensetracker.data

import online.futuret.expensetracker.ui.transactions.Transaction
import java.text.SimpleDateFormat
import java.util.Date
import java.util.Locale
import java.util.Locale.getDefault


private val displayDateFormat = SimpleDateFormat("dd/MM", getDefault())

fun TransactionEntity.toTransaction(): Transaction {
    return Transaction(
        id = id,
        title = note.ifBlank { "Giao dịch" },
        category = "Khác",
        date = displayDateFormat.format(Date(date)),
        amount = "${amount.toLong()}đ",
        isExpense = isExpense
    )
}