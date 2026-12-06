package online.futuret.expensetracker.ui.addtransaction

import androidx.lifecycle.SavedStateHandle
import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.channels.Channel
import kotlinx.coroutines.delay
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.asStateFlow
import kotlinx.coroutines.flow.receiveAsFlow
import kotlinx.coroutines.flow.update
import kotlinx.coroutines.launch
import online.futuret.expensetracker.data.TransactionRepository
import javax.inject.Inject
import kotlin.time.Duration.Companion.milliseconds

@HiltViewModel
class AddTransactionViewModel @Inject constructor(private val repository: TransactionRepository,
                                                  savedStateHandle: SavedStateHandle
) : ViewModel() {

    private val _uiState = MutableStateFlow(AddTransactionUiState())
    val uiState = _uiState.asStateFlow()

    private val _saveSuccessEvent = Channel<Unit>(Channel.BUFFERED)
    val saveSuccessEvent = _saveSuccessEvent.receiveAsFlow()

    private val transactionId = savedStateHandle.get<Long>("transactionId")?.takeIf { it != -1L }

    init {
        if(transactionId != null){
            viewModelScope.launch {
                val existing = repository.getById(transactionId)
                if (existing != null) {
                    _uiState.update { current -> current.copy(
                        amount = existing.amount.toLong().toString(),
                        note = existing.note,
                        isExpense = existing.isExpense,
                        editingId = existing.id
                    ) }
                }
            }
        }
    }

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
                    val editingId = current.editingId
                    if (editingId != null){
                        delay(500.milliseconds)
                        repository.update(editingId,current.amount.toDouble(),current.note,current.isExpense)
                    }else{
                        delay(500.milliseconds)
                        repository.add(
                            amount = current.amount.toDouble(),
                            note = current.note,
                            isExpense = current.isExpense
                        )
                    }


                    _uiState.update { AddTransactionUiState() }
                    _saveSuccessEvent.send(Unit)
                }catch (e: Exception){
                    _uiState.update { current -> current.copy(saveStatus = SaveStatus.Error(e.message ?: "Có lỗi xảy ra")) }
                }

            }

        }
    }
}