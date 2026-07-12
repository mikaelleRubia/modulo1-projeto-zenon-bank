package br.com.zenon;

import java.math.BigDecimal;
import java.util.Objects;

public record TransactionCustomer(String name, BigDecimal oldBalance, BigDecimal newBalance) {


    public TransactionCustomer{
        Objects.requireNonNull(name);
        Objects.requireNonNull(oldBalance);
        Objects.requireNonNull(newBalance);
        if (oldBalance.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException(" ### O valor de oldBalance deve ser positivo " + oldBalance);
        if (newBalance.compareTo(BigDecimal.ZERO) < 0) throw new IllegalArgumentException(" ### O valor de  newBalance deve ser positivo " + newBalance);
        if (name.trim().isEmpty()) throw new IllegalArgumentException(" ### O valor de name esta vazio ");
    }
}
