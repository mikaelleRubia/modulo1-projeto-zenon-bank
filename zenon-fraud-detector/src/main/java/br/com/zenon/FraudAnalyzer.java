package br.com.zenon;
import java.math.BigDecimal;
import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class FraudAnalyzer {
    private final List<Transaction> transactions;

    public FraudAnalyzer(List<Transaction> transactions) {
        this.transactions = transactions;
    }

    public List<Transaction> readIsFaud() {
        return transactions.stream()
                .filter(Transaction::isFraud)
                .toList();

    }
    public List<Transaction> readIsFaudValueLarger(int limit) {

        return transactions.stream()
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .filter(Transaction::isFraud)
                .limit(limit)
                .toList();
    }

    public List<String> readIsFaudLargerClients( int limit) {

        return transactions.stream()
                .sorted(Comparator.comparing(Transaction::amount).reversed())
                .filter(Transaction::isFraud)
                .map(transaction -> transaction.origin().name())
                .limit(limit)
                .toList();

    }

    public BigDecimal calculateTotalFraud(){
        return transactions.stream()
                .filter(Transaction::isFraud)
                .map(Transaction::amount)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
    }

    public Map<TransactionType, Long> countFraudByType() {

        return transactions.stream()
                .filter(Transaction::isFraud)
                .collect(Collectors.groupingBy(Transaction::type, Collectors.counting()));

    }



}
