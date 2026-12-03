package online.futuret.expensetracker.data

import androidx.room.Entity
import androidx.room.PrimaryKey

@Entity(tableName = "categories")
data class CategoryEntity(
    @PrimaryKey(autoGenerate = true)
    val id: Long = 0,
    val name: String
)

fun defaultCategories(): List<CategoryEntity> = listOf(
    CategoryEntity(name = "Ăn uống"),
    CategoryEntity(name = "Di chuyển"),
    CategoryEntity(name = "Hóa đơn"),
    CategoryEntity(name = "Giải trí"),
    CategoryEntity(name = "Lương"),
    CategoryEntity(name = "Khác")
)