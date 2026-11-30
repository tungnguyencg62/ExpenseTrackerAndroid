package online.futuret.expensetracker.ui.addtransaction

import android.util.Log
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material3.Button
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.runtime.Composable
import androidx.compose.runtime.collectAsState
import androidx.compose.runtime.getValue
import androidx.compose.runtime.mutableStateOf
import androidx.compose.runtime.remember
import androidx.compose.runtime.setValue
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.lifecycle.compose.collectAsStateWithLifecycle
import androidx.lifecycle.viewmodel.compose.viewModel
import online.futuret.expensetracker.ui.transactions.AddTransactionViewModel

@Composable
fun AddTransactionScreen(viewModel: AddTransactionViewModel = viewModel()) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()

    var amount by remember { mutableStateOf("") }
    var note by remember { mutableStateOf("") }
    var isExpense by remember { mutableStateOf(true) }
    var hasAttemptedSave by remember { mutableStateOf(false) }

    val isAmountValid = amount.isNotBlank() && amount.toDoubleOrNull() != null

    Column(modifier = Modifier
        .fillMaxSize()
        .padding(16.dp)) {
        Text("Thêm giao dịch", style = MaterialTheme.typography.titleLarge)

        // 👇 Dòng TẠM, chỉ để xác nhận ViewModel đã kết nối đúng — sẽ xóa ở Bước 3.5
        Text(
            text = "Debug uiState: $uiState",
            style = MaterialTheme.typography.bodySmall,
            color = Color.Gray
        )

        Spacer(modifier = Modifier.height(16.dp))

        TransactionTypeToggle(isExpense = isExpense, onTypeChange = { isExpense = it })
        Spacer(modifier = Modifier.height(16.dp))

        AmountField(amount = amount, onAmountChange = {input ->
            if (input.isEmpty() || input.all { it.isDigit() }) {
                amount = input
            }
        }, isError = hasAttemptedSave && !isAmountValid)
        Spacer(modifier = Modifier.height(8.dp))

        NoteField(note = note, onNoteChange = { note = it })
        Spacer(modifier = Modifier.height(24.dp))

        Button(
            onClick = {
                hasAttemptedSave = true
                if (isAmountValid){
                    Log.d("AddTransaction", "Lưu: amount=$amount, note=$note, isExpense=$isExpense")
                }

            },
            modifier = Modifier.fillMaxWidth()
        ) {
            Text("Lưu")
        }
    }
}

@Composable
fun AmountField(
    amount: String,
    onAmountChange: (String) -> Unit,
    isError: Boolean = false
) {
    TextField(
        value = amount,
        onValueChange = onAmountChange,
        label = { Text("Số tiền") },
        isError = isError,
        supportingText = {
            if (isError) {
                Text("Số tiền không hợp lệ")
            }
        },
        keyboardOptions = KeyboardOptions(keyboardType = KeyboardType.Number),
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun NoteField(
    note: String,
    onNoteChange: (String) -> Unit
) {
    TextField(
        value = note,
        onValueChange = onNoteChange,
        label = { Text("Ghi chú") },
        modifier = Modifier.fillMaxWidth()
    )
}

@Composable
fun TransactionTypeToggle(
    isExpense: Boolean,
    onTypeChange: (Boolean) -> Unit
) {
    SingleChoiceSegmentedButtonRow(modifier = Modifier.fillMaxWidth()) {
        SegmentedButton(
            selected = isExpense,
            onClick = { onTypeChange(true) },
            shape = SegmentedButtonDefaults.itemShape(index = 0, count = 2)
        ) {
            Text("Chi tiêu")
        }
        SegmentedButton(
            selected = !isExpense,
            onClick = { onTypeChange(false) },
            shape = SegmentedButtonDefaults.itemShape(index = 1, count = 2)
        ) {
            Text("Thu nhập")
        }
    }
}















