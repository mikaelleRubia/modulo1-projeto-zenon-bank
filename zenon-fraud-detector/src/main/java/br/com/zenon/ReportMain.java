package br.com.zenon;
import br.com.zenon.TransactionReport.Statistics;

public class ReportMain {

    static void main() {
        var report = new TransactionReport();
        Statistics statistics = report.generationReport("data/PS_20174392719_1491204439457_log.csv");
        IO.println("""
                total de linhas: %d
                total de fraudes: %d
                toal transacionado: %d
                """.formatted(statistics.totalTransaction(), statistics.totalFrauds(), statistics.totalAmount()));

    }
}
