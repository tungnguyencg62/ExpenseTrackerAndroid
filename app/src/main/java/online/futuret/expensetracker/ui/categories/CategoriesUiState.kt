package online.futuret.expensetracker.ui.categories

import online.futuret.expensetracker.data.CategoryEntity

data class CategoriesUiState(
    val categories: List<CategoryEntity> = emptyList(),
    val newCategoryName: String = "",

)
