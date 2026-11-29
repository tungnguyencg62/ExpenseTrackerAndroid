package online.futuret.expensetracker.ui.transactions

import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Row
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.width
import androidx.compose.material3.Card
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier
import androidx.compose.ui.unit.dp
import online.futuret.expensetracker.ui.theme.ExpenseRed
import online.futuret.expensetracker.ui.theme.IncomeGreen

@Composable
fun DashboardScreen(){
    Column(
        modifier = Modifier.fillMaxSize().padding(16.dp)
    ) {
        Card(modifier = Modifier.fillMaxWidth()) {
            Column(modifier = Modifier.padding(16.dp)) {
                Text(
                    text = "Số dư hiện tại",
                    style = MaterialTheme.typography.headlineMedium
                )
                Spacer(modifier = Modifier.height(4.dp))
                Text(
                    text = "5.000.000đ",
                    style = MaterialTheme.typography.headlineMedium
                )
            }
        }
        Spacer(modifier = Modifier.height(16.dp))

        Row(modifier = Modifier.fillMaxWidth()) {
            Card(modifier = Modifier.weight(1f)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Thu nhập tháng", style = MaterialTheme.typography.bodySmall)
                    Text(
                        text = "10.000.000đ",
                        style = MaterialTheme.typography.titleMedium,
                        color = IncomeGreen
                    )
                }
            }
            Spacer(modifier = Modifier.width(8.dp))
            Card(modifier = Modifier.weight(1f)) {
                Column(modifier = Modifier.padding(16.dp)) {
                    Text("Chi tiêu tháng", style = MaterialTheme.typography.bodySmall)
                    Text(
                        text = "5.000.000đ",
                        style = MaterialTheme.typography.titleMedium,
                        color = ExpenseRed
                    )
                }
            }
        }
    }
}