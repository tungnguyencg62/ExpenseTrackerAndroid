package online.futuret.expensetracker.ui.wallets


import online.futuret.expensetracker.data.WalletWithBalance

data class WalletsUiState(
    val wallets: List<WalletWithBalance> = emptyList(),
    val newWalletName: String = ""
)
