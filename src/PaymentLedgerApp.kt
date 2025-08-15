import java.math.BigDecimal

data class Transaction(
    val id: String,
    val fromUser: String,
    val toUser: String,
    val currency: Currency,
    val amount: BigDecimal
)

enum class Currency {
    EUR, USD, GBP, JPY, CHF, AUD, CAD, CNY, SEK, NZD
}

fun main(){
    val transactions = listOf(
        Transaction("T1", "A", "B", Currency.USD, BigDecimal("50.00")),
        Transaction("T2", "B", "C", Currency.EUR, BigDecimal("30.00")),
        Transaction("T3", "C", "A", Currency.USD, BigDecimal("20.00")),
        Transaction("T4", "A", "B", Currency.EUR, BigDecimal("-10.00")), // refund
        Transaction("T2", "B", "C", Currency.CHF, BigDecimal("30.00"))   // duplicate
    )
    val ledgerService = LedgerService()
    val balances = ledgerService.computeBalances(transactions)
    // Sort the balances map by amount in descending order
    val sortedBalances = balances.entries.sortedByDescending { it.value }
    println("Balances:")
    sortedBalances.forEach { (user, balance) ->
        println("$user: $balance")
    }
}