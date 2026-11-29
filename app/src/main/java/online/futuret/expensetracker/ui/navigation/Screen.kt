package online.futuret.expensetracker.ui.navigation

import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.filled.Add

import androidx.compose.material.icons.filled.Dashboard
import androidx.compose.material.icons.filled.Home
import androidx.compose.ui.graphics.vector.ImageVector

sealed class Screen(val route: String,val label: String, val icon: ImageVector) {
    object Dashboard: Screen("dashboard","Tổng quan", Icons.Default.Home)
    object Transactions: Screen("transactions","Giao dịch", Icons.Default.Dashboard)
    object AddTransaction: Screen("add_transaction","Thêm", Icons.Filled.Add)
}