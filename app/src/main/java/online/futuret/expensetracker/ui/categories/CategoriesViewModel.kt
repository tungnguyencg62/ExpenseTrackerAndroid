package online.futuret.expensetracker.ui.categories

import androidx.lifecycle.ViewModel
import androidx.lifecycle.viewModelScope
import dagger.hilt.android.lifecycle.HiltViewModel
import kotlinx.coroutines.flow.MutableStateFlow
import kotlinx.coroutines.flow.SharingStarted
import kotlinx.coroutines.flow.combine
import kotlinx.coroutines.flow.stateIn
import kotlinx.coroutines.launch
import online.futuret.expensetracker.data.CategoryRepository
import javax.inject.Inject


@HiltViewModel
class CategoriesViewModel @Inject constructor(private val repository: CategoryRepository) :
    ViewModel() {
    private val _newCategoryName = MutableStateFlow("")

    val uiState = combine(
        repository.getAll(),
        _newCategoryName
    ) { categories, newName ->
        CategoriesUiState(categories = categories, newCategoryName = newName)
    }
        .stateIn(
            viewModelScope,
            SharingStarted.WhileSubscribed(5000),
            CategoriesUiState()
        )

    fun onNewCategoryNameChange(name: String){
        _newCategoryName.value = name
    }

    fun onAddClick(){
        val name = _newCategoryName.value.trim()
        if (name.isNotEmpty()){
            viewModelScope.launch {
                repository.add(name)
                _newCategoryName.value = ""
            }
        }
    }

    fun onDeleteClick(id: Long){
        viewModelScope.launch {
            repository.delete(id)
        }
    }
}



















