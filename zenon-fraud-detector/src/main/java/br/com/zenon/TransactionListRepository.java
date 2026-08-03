package br.com.zenon;

import java.util.List;
import java.util.Objects;
import java.util.Optional;

public class TransactionListRepository implements TransactionRepository {
    private List<Transaction> transactions;

    public TransactionListRepository(List<Transaction> transactions) {
        Objects.requireNonNull(transactions, "transactions cannot be null");
        this.transactions = transactions;
    }

    public Optional<Transaction> findByOriginName(String origiName){
        return transactions.stream()
                .filter(
                transaction -> transaction.origin()
                .name().equals(origiName))
                .findFirst();
    }
}
