package online.futuret.expensetracker.ui.addtransaction

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import online.futuret.expensetracker.data.TransactionRepository

class AddTransactionViewModel(private val repository: TransactionRepository) : ViewModel() {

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
                    repository.add(
                        amount = current.amount.toDouble(),
                        note = current.note,
                        isExpense = current.isExpense
                    )

                    _uiState.update { AddTransactionUiState() }
                }catch (e: Exception){
                    _uiState.update { current -> current.copy(saveStatus = SaveStatus.Error(e.message ?: "Có lỗi xảy ra")) }
                }

            }

        }
    }
}