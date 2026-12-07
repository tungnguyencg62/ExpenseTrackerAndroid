package online.futuret.expensetracker.ui.navigation

import androidx.compose.foundation.layout.padding
import androidx.compose.material3.Icon
import androidx.compose.material3.NavigationBar
import androidx.compose.material3.NavigationBarItem
import androidx.compose.material3.Scaffold
import androidx.compose.material3.Text
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.navigation.NavController
import androidx.navigation.compose.NavHost
import androidx.navigation.compose.composable
import androidx.navigation.compose.currentBackStackEntryAsState
import androidx.navigation.compose.rememberNavController
import androidx.navigation.navArgument
import online.futuret.expensetracker.ui.addtransaction.AddTransactionScreen
import online.futuret.expensetracker.ui.budgets.BudgetsScreen
import online.futuret.expensetracker.ui.categories.CategoriesScreen
import online.futuret.expensetracker.ui.dashboard.DashboardScreen
import online.futuret.expensetracker.ui.statistics.StatisticsScreen
import online.futuret.expensetracker.ui.transactions.TransactionsScreen
import online.futuret.expensetracker.ui.wallets.WalletsScreen


@Composable
fun AppNavigation() {
    val navController = rememberNavController()

    Scaffold(
        bottomBar = { AppBottomBar(navController) }
    ) {innerPadding ->
        NavHost(
            navController = navController,
            startDestination = Screen.Dashboard.route,
            modifier = Modifier.padding(innerPadding)
        ){
            composable(Screen.Dashboard.route){DashboardScreen()}
            composable(Screen.Transactions.route){TransactionsScreen(
                onTransactionClick = {id ->
                    navController.navigate("add_transaction?transactionId=$id")
                },
                onManageWalletsClick = {
                    navController.navigate(Screen.Wallets.route)
                },
                onManageCategoriesClick = {
                    navController.navigate(Screen.Categories.route)
                },
                onManageBudgetsClick = {
                    navController.navigate(Screen.Budgets.route)
                }
            )}
            composable(Screen.AddTransaction.route,
                arguments = listOf(navArgument("transactionId"){
                    type = androidx.navigation.NavType.LongType
                    defaultValue = -1L
                })){backStackEntry ->

                AddTransactionScreen(
                    onBack = {navController.popBackStack()},
                    onSaveSuccess = {
                        navController.navigate(Screen.Transactions.route){
                            popUpTo(navController.graph.startDestinationId) { saveState = true }
                            launchSingleTop = true
                            restoreState = true
                        }
                    }
                )
            }
            composable(Screen.Categories.route){CategoriesScreen(navController = navController)}
            composable(Screen.Wallets.route){WalletsScreen(navController = navController)}
            composable(Screen.Budgets.route){BudgetsScreen(navController = navController)}
            composable(Screen.Statistics.route){StatisticsScreen()}
        }
    }
}

@Composable
fun AppBottomBar(navController: NavController){
    val items = listOf(
        Screen.Dashboard,
        Screen.Transactions,
        Screen.AddTransaction,
        Screen.Statistics
    )
    val navBackStackEntry by navController.currentBackStackEntryAsState()
    val currentRoute = navBackStackEntry?.destination?.route

    NavigationBar{
        items.forEach { screen ->
            NavigationBarItem(
                icon = { Icon(screen.icon, contentDescription = screen.label) },
                label = { Text(screen.label) },
                selected = currentRoute == screen.route,
                onClick = {
                    navController.navigate(screen.route) {
                        popUpTo(navController.graph.startDestinationId) {saveState = true}
                        launchSingleTop = true
                        restoreState = true
                    }
                }
            )
        }
    }
}













