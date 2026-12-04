package online.futuret.expensetracker.data

import androidx.room.Dao
import androidx.room.Delete
import androidx.room.Insert
import androidx.room.Query
import androidx.room.Update
import kotlinx.coroutines.flow.Flow


@Dao
interface WalletDao {
    @Insert
    suspend fun insert(wallet: WalletEntity)

    @Update
    suspend fun update(wallet: WalletEntity)

    @Delete
    suspend fun delete(wallet: WalletEntity)

    @Query(
        """
        SELECT wallets.id AS id, wallets.name AS name,
               COALESCE(SUM(CASE WHEN transactions.isExpense = 1 THEN -transactions.amount ELSE transactions.amount END), 0) AS balance
        FROM wallets
        LEFT JOIN transactions ON transactions.walletId = wallets.id
        GROUP BY wallets.id
        ORDER BY wallets.name ASC
        """
    )
    fun getAllWithBalance(): Flow<List<WalletWithBalance>>

    @Query("SELECT * FROM wallets WHERE id = :id")
    suspend fun getById(id: Long): WalletEntity?
}













