package br.com.zenon;

import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.Optional;
import java.util.stream.Stream;

public class TransactionReport {


    private record ReportTransaction( BigDecimal amount, boolean isFraud) { }


    public record Statistics(long totalTransaction, long totalFrauds, BigDecimal totalAmount) {
        private final static  Statistics ZERO = new Statistics(0,0,BigDecimal.ZERO);
        private  Statistics addTransaction(ReportTransaction rt){
            return new Statistics(
                    totalTransaction +1,
                    totalFrauds +(rt.isFraud ? 1 : 0),
                    totalAmount.add(rt.amount));
        }


        private  Statistics add(Statistics other){
            return new Statistics(
                    totalTransaction + other.totalTransaction,
                    totalFrauds + other.totalFrauds,
                    totalAmount.add(other.totalAmount));
        }
    }


    public Statistics generationReport(String filename) {
//        limitação de memoria
        Path path = Path.of(filename);
        try (Stream<String> lines = Files.lines(path)){
            return lines
                    .skip(1)
                    .map(this::parseReportTransaction)
                    .filter(Optional::isPresent)
                    .map(Optional::get)
                    .reduce(
                            Statistics.ZERO,
                            Statistics::addTransaction
                            ,Statistics::add);

        } catch (Exception ex) {
            throw new RuntimeException("File read error: " + filename, ex);
        }
    }


    public Optional<ReportTransaction> parseReportTransaction(String line) {
        try {
            String[] chunks = line.split(",");

            BigDecimal amount = new BigDecimal(chunks[2]);
            boolean valor = "1".equals(chunks[9]);

            return Optional.of(new ReportTransaction(amount, valor));

        } catch (NumberFormatException ex) {
            System.err.println("Amount não pode ser vazio ou null: " + line + " | " + ex);
            return Optional.empty();
        } catch (Exception ex) {
            System.err.println("File read error: " + line + " | " + ex);
            return Optional.empty();
        }
    }

}
