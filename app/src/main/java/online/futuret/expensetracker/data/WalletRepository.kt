package online.futuret.expensetracker.data

import javax.inject.Inject

class WalletRepository @Inject constructor(
    private val walletDao: WalletDao
) {

    fun getAllWithBalance() = walletDao.getAllWithBalance()

    suspend fun add(name: String) = walletDao.insert(WalletEntity(name = name))

    suspend fun update(id: Long,wallet: WalletEntity) {
        val existing = walletDao.getById(id) ?: return
        walletDao.update(existing.copy(name = wallet.name))

    }

    suspend fun delete(id: Long) {
        val existing = walletDao.getById(id) ?: return
        walletDao.delete(existing)
    }


}