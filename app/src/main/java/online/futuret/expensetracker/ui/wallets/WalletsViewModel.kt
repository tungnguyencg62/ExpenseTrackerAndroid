package online.futuret.expensetracker.ui.wallets

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import online.futuret.expensetracker.data.WalletRepository
import javax.inject.Inject


@HiltViewModel
class WalletsViewModel @Inject constructor(
    private val repository: WalletRepository
) : ViewModel() {

    private val _newWalletName = MutableStateFlow("")

    val uiState = combine(
        repository.getAllWithBalance(),
        _newWalletName
    ) { wallets, newName ->
        WalletsUiState(wallets = wallets, newWalletName = newName)
    }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(),
            WalletsUiState()
        )

    fun onNewWalletNameChange(name: String){
        _newWalletName.value = name
    }

    fun onAddClick(){
        val name = _newWalletName.value.trim()
        if(name.isNotBlank()){
            viewModelScope.launch{
                repository.add(name)
                _newWalletName.value = ""
            }
        }
    }

    fun onDeleteClick(id: Long){
        viewModelScope.launch {
            repository.delete(id)
        }
    }
}