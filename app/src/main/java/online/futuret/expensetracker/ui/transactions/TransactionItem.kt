package online.futuret.expensetracker.ui.transactions

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.padding
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import online.futuret.expensetracker.ui.theme.ExpenseRed
import online.futuret.expensetracker.ui.theme.IncomeGreen


@Composable
fun TransactionItem(transaction: Transaction,onClick: () -> Unit) {
    Row(
        modifier = Modifier
            .fillMaxWidth()
            .background(MaterialTheme.colorScheme.surface)
            .clickable(onClick = onClick)
            .padding(horizontal = 16.dp, vertical = 8.dp)
    ) {
        Column(modifier = Modifier.weight(1f)) {
            Text(
                text = transaction.title,
                style = MaterialTheme.typography.bodyLarge
            )
            Text(
                text = "${transaction.category} · ${transaction.date}",
                style = MaterialTheme.typography.bodySmall
            )
        }

        Text(
            text = (if (transaction.isExpense) "-" else "+") + transaction.amount,
            style = MaterialTheme.typography.titleMedium,
            color = if (transaction.isExpense) ExpenseRed else IncomeGreen
        )
    }
}