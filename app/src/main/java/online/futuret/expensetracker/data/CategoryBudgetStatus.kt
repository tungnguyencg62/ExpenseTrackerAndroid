package online.futuret.expensetracker.data

data class CategoryBudgetStatus(
    val categoryId: Long,
    val categoryName: String,
    val limitAmount: Double,
    val spentAmount: Double
)
