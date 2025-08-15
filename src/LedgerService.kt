import java.math.BigDecimal

class LedgerService {

    fun computeBalances(transactions: List<Transaction>): Map<String, BigDecimal> {
        val balances = mutableMapOf<String, BigDecimal>()
        val seenTransactions = mutableSetOf<String>()

        for (transaction in transactions) {

            if (transaction.id in seenTransactions) {
                // Skip duplicate transactions
                continue
            }

            balances[transaction.fromUser] =
                balances.getOrDefault(transaction.fromUser, BigDecimal.ZERO).subtract(transaction.amount)
            balances[transaction.toUser] =
                balances.getOrDefault(transaction.toUser, BigDecimal.ZERO).add(transaction.amount)

            seenTransactions.add(transaction.id)
        }

        return balances
    }
}