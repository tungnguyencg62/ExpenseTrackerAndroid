package online.futuret.expensetracker.ui.transactions

import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.lazy.LazyColumn
import androidx.compose.foundation.lazy.items
import androidx.compose.material3.HorizontalDivider
import androidx.compose.runtime.Composable
import androidx.compose.runtime.getValue
import androidx.compose.ui.Modifier
import androidx.compose.ui.platform.LocalContext
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import online.futuret.expensetracker.FinanceTrackerApplication
import online.futuret.expensetracker.di.ViewModelFactory


@Composable
fun TransactionsScreen(viewModel: TransactionsViewModel = viewModel(
    factory = ViewModelFactory(
        (LocalContext.current.applicationContext as FinanceTrackerApplication).repository
    )
)) {
    val transactions by viewModel.transactions.collectAsStateWithLifecycle()

    LazyColumn(modifier = Modifier.fillMaxSize()) {
        items(transactions){
            TransactionItem(transaction = it)
            HorizontalDivider()
        }
    }
}