package online.futuret.expensetracker.ui.addtransaction

import androidx.compose.foundation.background
import androidx.compose.foundation.clickable
import androidx.compose.foundation.interaction.MutableInteractionSource
import androidx.compose.foundation.layout.Box
import androidx.compose.foundation.layout.Column
import androidx.compose.foundation.layout.Spacer
import androidx.compose.foundation.layout.fillMaxSize
import androidx.compose.foundation.layout.fillMaxWidth
import androidx.compose.foundation.layout.height
import androidx.compose.foundation.layout.padding
import androidx.compose.foundation.layout.size
import androidx.compose.foundation.text.KeyboardOptions
import androidx.compose.material.icons.Icons
import androidx.compose.material.icons.automirrored.filled.ArrowBack
import androidx.compose.material3.Button
import androidx.compose.material3.CircularProgressIndicator
import androidx.compose.material3.Icon
import androidx.compose.material3.IconButton
import androidx.compose.material3.MaterialTheme
import androidx.compose.material3.Scaffold
import androidx.compose.material3.SegmentedButton
import androidx.compose.material3.SegmentedButtonDefaults
import androidx.compose.material3.SingleChoiceSegmentedButtonRow
import androidx.compose.material3.Text
import androidx.compose.material3.TextField
import androidx.compose.material3.TopAppBar
import androidx.compose.runtime.Composable
import androidx.compose.runtime.LaunchedEffect
import androidx.compose.runtime.getValue
import androidx.compose.runtime.remember
import androidx.compose.ui.Alignment
import androidx.compose.ui.Modifier
import androidx.compose.ui.graphics.Color
import androidx.compose.ui.text.input.KeyboardType
import androidx.compose.ui.unit.dp
import androidx.hilt.lifecycle.viewmodel.compose.hiltViewModel
import androidx.lifecycle.compose.collectAsStateWithLifecycle

@Composable
fun AddTransactionScreen(
    viewModel: AddTransactionViewModel = hiltViewModel(),
    onBack: () -> Unit,
    onSaveSuccess: () -> Unit
) {
    val uiState by viewModel.uiState.collectAsStateWithLifecycle()
    val isEditing = uiState.editingId != null

    LaunchedEffect(Unit) {
        viewModel.saveSuccessEvent.collect {
            onSaveSuccess()
        }
    }



    Box(modifier = Modifier.fillMaxSize()) {
        Scaffold(topBar = {
            TopAppBar(
                title = { Text(if (isEditing) "Sửa giao dịch" else "Thêm giao dịch") },
                navigationIcon = {
                    IconButton(onClick = onBack) {
                        Icon(Icons.AutoMirrored.Filled.ArrowBack, contentDescription = "Quay lại")
                    }
                }
            )
        }) { innerPadding ->
            Column(
                modifier = Modifier
                    .fillMaxSize()
                    .padding(innerPadding)
                    .padding(16.dp)
            ) {
                Text(
                    if (isEditing) "Sửa giao dịch" else "Thêm giao dịch",
                    style = MaterialTheme.typography.titleLarge
                )



                Spacer(modifier = Modifier.height(16.dp))

                TransactionTypeToggle(
                    isExpense = uiState.isExpense,
                    onTypeChange = { viewModel.onTypeChange(it) })
                Spacer(modifier = Modifier.height(16.dp))

                AmountField(amount = uiState.amount, onAmountChange = { input ->
                    if (input.isEmpty() || input.all { it.isDigit() }) {
                        viewModel.onAmountChange(input)
                    }
                }, isError = uiState.hasAttemptedSave && !uiState.isAmountValid)
                Spacer(modifier = Modifier.height(8.dp))

                NoteField(note = uiState.note, onNoteChange = { viewModel.onNoteChange(it) })
                Spacer(modifier = Modifier.height(24.dp))

                Button(
                    onClick = {
                        viewModel.onSaveClick()

                    },
                    enabled = uiState.saveStatus != SaveStatus.Saving,
                    modifier = Modifier.fillMaxWidth()
                ) {
                    Text(if (isEditing) "Cập nhật" else "Lưu")
//                    if (uiState.saveStatus == SaveStatus.Saving) {
//                        CircularProgressIndicator(
//                            modifier = Modifier.size(20.dp),
//                            strokeWidth = 2.dp,
//                            color = MaterialTheme.colorScheme.onPrimary
//                        )
//                    } else {
//                        Text(if (isEditing) "Cập nhật" else "Lưu")
//                    }

                }
                val saveStatus = uiState.saveStatus
                if (saveStatus is SaveStatus.Error) {
                    Text(
                        text = saveStatus.message,
                        color = MaterialTheme.colorScheme.error,
                        style = MaterialTheme.typography.bodySmall,
                        modifier = Modifier.padding(top = 8.dp)
                    )
                }
            }

        }
        if(uiState.saveStatus == SaveStatus.Saving){
            Box(
                modifier = Modifier
                    .fillMaxSize()
                    .background(Color.Black.copy(alpha = 0.4f))
                    .clickable(
                        interactionSource = remember { MutableInteractionSource() },
                        indication = null
                    ) { }
            ) {
                CircularProgressIndicator(
                    modifier = Modifier
                        .size(56.dp)
                        .align(Alignment.Center),
                    color = Color.White
                )
            }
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















