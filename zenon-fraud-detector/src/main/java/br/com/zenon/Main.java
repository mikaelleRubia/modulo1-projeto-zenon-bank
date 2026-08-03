package br.com.zenon;

import java.math.BigDecimal;
import java.util.List;
import java.util.stream.Stream;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {
    static void main() {
        Transaction t1 = new Transaction(1, TransactionType.PAYMENT, new BigDecimal("9839.64"), new TransactionCustomer("C1231006815", new BigDecimal("170136.0"), new BigDecimal("160296.36")), new TransactionCustomer("M1979787155", new BigDecimal("0.0"), new BigDecimal("0.0")), false, false);
        Transaction t2 = new Transaction(743, TransactionType.CASH_OUT, new BigDecimal("850002.52"), new TransactionCustomer("C1280323807", new BigDecimal("850002.52"), new BigDecimal("0.0")), new TransactionCustomer("C873221189", new BigDecimal("6510099.11"), new BigDecimal("7360101.63")), true, false);
        IO.println(t1);
        IO.println(t2);


        IO.println("----------------------------------------------------------------------");
        var transactionIngestor = new TransactionIngestor();
        List<Transaction> transactions = transactionIngestor.read("data/PS_20174392719_1491204439457_log.csv", 100000);
        IO.println("Transactions: " + transactions.size());
        transactions.stream().limit(10).forEach(IO::println);


        var fraudAnalyzer = new FraudAnalyzer(transactions);
        List<Transaction> transactions02 = fraudAnalyzer.readIsFaud();
        List<Transaction> transactions03 = fraudAnalyzer.readIsFaudValueLarger( 3);
        IO.println("1. Total de Fraudes: " + transactions02.size());

        IO.println("2. Top: " + transactions03.size() + " Fraudes de Maior Valor:" );
        transactions03.stream()
                .map(Transaction::amount)
                .forEach(amount -> IO.println(amount.toPlainString()));

        List<String> transactions04 = fraudAnalyzer.readIsFaudLargerClients(5);

        IO.println("3. Clientes Suspeitos:");

        IO.println("4. Prejuízo Total: " + fraudAnalyzer.calculateTotalFraud());

        IO.println("5. Fraudes por Tipo: \n" + fraudAnalyzer.countFraudByType());



        TransactionRepository transactionRepository;
        transactionRepository = new TransactionListRepository(transactions);
        var name = "C123100681m";
        transactionRepository.findByOriginName(name)
                .ifPresentOrElse(IO::println,() -> IO.println("Transacao não encontrada"));

        long startTimeList = System.nanoTime();
        var existingOriginName = "C1868032458";
        transactionRepository.findByOriginName(existingOriginName)
                .ifPresentOrElse(IO::println,() -> IO.println("Transacao não encontrada"));

        long endTimeList = System.nanoTime();
        IO.println("Time to find transaction by name: " + (endTimeList - startTimeList) / 1_000_000.0 + " nanoseconds");


        transactionRepository = new TransactionMapRepository(transactions);
        startTimeList = System.nanoTime();
        existingOriginName = "C1868032458";
        transactionRepository.findByOriginName(existingOriginName)
                .ifPresentOrElse(IO::println,() -> IO.println("Transacao não encontrada"));

        endTimeList = System.nanoTime();
        IO.println("Time to find transactionMAP by name: " + (endTimeList - startTimeList) / 1_000_000.0 + " nanoseconds");


    }
}
