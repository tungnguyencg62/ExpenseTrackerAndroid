package online.futuret.expensetracker.ui.common


import java.text.NumberFormat
import java.util.Locale

private val currencyFormatter = NumberFormat.getNumberInstance(Locale.Builder().setLanguage("vi").setRegion("VN").build())

fun Double.toCurrencyString():String = "${currencyFormatter.format(this.toLong())}đ"
