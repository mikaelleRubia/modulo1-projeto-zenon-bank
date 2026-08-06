package br.com.zenon;
import br.com.zenon.TransactionReport.Statistics;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Currency;
import java.util.Locale;
import java.util.ResourceBundle;

public class ReportMain {

    static void main(String[] args) {
        String language = (args.length > 0) ? args[0] : "pt";
        var locale = Locale.of(language);

        var intergerFormatted = NumberFormat.getIntegerInstance(locale);
        var currencyFormatter = DecimalFormat.getCurrencyInstance(locale);

        currencyFormatter.setCurrency(Currency.getInstance("USD"));
        var report = new TransactionReport();
        Statistics statistics = report.generationReport("data/PS_20174392719_1491204439457_log.csv");

        var bundle = ResourceBundle.getBundle("report", locale);

        String msgTotalTransactions = bundle.getString("total.transactions");
        String msgTotalFraudes =bundle.getString("total.fraudes");
        String msgTotalLines =bundle.getString("total.lines");

        String formattedTotalTransaction = intergerFormatted.format(statistics.totalTransaction());
        String formattedTotalFrauds = intergerFormatted.format(statistics.totalFrauds());
        String formatteddotalAmount=currencyFormatter.format(statistics.totalAmount());

        IO.println("""
                %s: %s
                %s: %s
                %s: %s
                """.formatted(
                msgTotalTransactions,formattedTotalTransaction,
                msgTotalFraudes,formattedTotalFrauds,
                msgTotalLines, formatteddotalAmount));

    }
}
