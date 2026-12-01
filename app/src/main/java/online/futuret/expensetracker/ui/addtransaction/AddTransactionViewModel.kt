package online.futuret.expensetracker.ui.addtransaction

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import online.futuret.expensetracker.data.FakeTransactionRepository
import online.futuret.expensetracker.ui.transactions.Transaction
import java.io.IOException

class AddTransactionViewModel: ViewModel() {

    private val _uiState = MutableStateFlow(AddTransactionUiState())
    val uiState = _uiState.asStateFlow()

    fun onAmountChange(newAmount: String){
        if (newAmount.isEmpty() || newAmount.all {it.isDigit()}){
            _uiState.update { current -> current.copy(amount = newAmount) }
        }
    }

    fun onNoteChange(newNote: String){
        _uiState.update { current -> current.copy(note = newNote) }
    }

    fun onTypeChange(isExpense: Boolean){
        _uiState.update { current -> current.copy(isExpense = isExpense) }
    }

    fun onSaveClick(){
        _uiState.update { current -> current.copy(hasAttemptedSave = true) }

        val current = _uiState.value
        val canSave = current.isAmountValid && current.saveStatus != SaveStatus.Saving

        if (canSave){
            viewModelScope.launch {
                _uiState.update { current -> current.copy(saveStatus = SaveStatus.Saving) }
                try {
                    FakeTransactionRepository.add(
                        Transaction(
                            title = current.note.ifBlank { "Giao dịch" },
                            category = "Khác",      // tạm thời hardcode — màn Categories sẽ làm thật ở Giai đoạn 7
                            date = "Hôm nay",       // tạm thời hardcode — xử lý ngày thật khi có Room (Giai đoạn 5)
                            amount = "${current.amount}đ",
                            isExpense = current.isExpense
                        )
                    )
                    _uiState.update { AddTransactionUiState() }
                }catch (e: IOException){
                    _uiState.update { current -> current.copy(saveStatus = SaveStatus.Error(e.message ?: "Có lỗi xảy ra")) }
                }

            }

        }
    }
}