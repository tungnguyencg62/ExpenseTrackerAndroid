package online.futuret.expensetracker.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add

import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Home
import androidx.compose.material.icons.filled.LineStyle
import androidx.compose.material.icons.rounded.BarChart
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String,val label: String, val icon: ImageVector, val navigateRoute: String = route) {
    object Dashboard: Screen("dashboard","Tổng quan", Icons.Default.Home)
    object Transactions: Screen("transactions","Giao dịch", Icons.Default.Dashboard)
    object AddTransaction: Screen("add_transaction?transactionId={transactionId}","Thêm",
        Icons.Filled.Add,navigateRoute = "add_transaction")
    object Categories : Screen("categories","Danh mục", Icons.Default.LineStyle)
    object Wallets : Screen("wallets","Ví", Icons.Default.Dashboard)
    object Budgets : Screen("budgets","Ngân sách", Icons.Default.Dashboard)
    object Statistics : Screen("statistics", "Thống kê", Icons.Rounded.BarChart)

}