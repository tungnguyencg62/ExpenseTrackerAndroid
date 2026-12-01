package online.futuret.expensetracker.ui.addtransaction

sealed interface SaveStatus {
    data object Idle: SaveStatus
    data object Saving: SaveStatus
    data class Error(val message: String): SaveStatus

}