package online.futuret.expensetracker.ui.transactions

import androidx.lifecycle.ViewModel
import online.futuret.expensetracker.data.FakeTransactionRepository

class TransactionsViewModel: ViewModel() {
    val transactions = FakeTransactionRepository.transactions
}