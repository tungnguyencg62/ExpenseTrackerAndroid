package online.futuret.expensetracker.data

import kotlinx.coroutines.flow.Flow
import javax.inject.Inject

class CategoryRepository @Inject constructor(private val dao: CategoryDao) {

    fun getAll(): Flow<List<CategoryEntity>> = dao.getAll()

    suspend fun add(name: String){
        dao.insert(CategoryEntity(name = name))
    }

    suspend fun update(id: Long,name: String){
        val existing = dao.getById(id) ?: return
        dao.update(existing.copy(name = name))
    }

    suspend fun delete(id: Long){
        val existing = dao.getById(id) ?: return
        dao.delete(existing)
    }
}