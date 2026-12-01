package online.futuret.expensetracker.data

import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import online.futuret.expensetracker.ui.transactions.Transaction
import java.io.IOException
import kotlin.time.Duration.Companion.milliseconds

object FakeTransactionRepository {
    private val _transactions = MutableStateFlow<List<Transaction>>(emptyList())
    val transactions = _transactions.asStateFlow()

    suspend fun add(transaction: Transaction){
        delay(500.milliseconds)
        // Lỗi giả lập có chủ đích — để bạn tự test: gõ "lỗi" vào ghi chú sẽ kích hoạt
        if (transaction.title.contains("lỗi",ignoreCase = true)) {
            throw IOException("Lỗi giả lập")
        }

        _transactions.update { current -> current + transaction }
    }
}