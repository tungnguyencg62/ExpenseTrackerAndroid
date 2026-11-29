package online.futuret.expensetracker.ui.transactions

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.ui.Modifier


@Composable
fun TransactionsScreen() {
    val danhSachMau = listOf(
        Transaction("Ăn trưa", "Ăn uống", "Hôm nay", "50.000đ", isExpense = true),
        Transaction("Lương tháng 11", "Lương", "25/11", "10.000.000đ", isExpense = false),
        Transaction("Xăng xe", "Di chuyển", "24/11", "80.000đ", isExpense = true),
        Transaction("Cà phê", "Ăn uống", "23/11", "35.000đ", isExpense = true),
        Transaction("Tiền thưởng", "Khác", "20/11", "500.000đ", isExpense = false),
        Transaction("Tiền điện", "Hóa đơn", "18/11", "250.000đ", isExpense = true),
    )

    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(danhSachMau){
            TransactionItem(transaction = it)
            HorizontalDivider()
        }
    }
}