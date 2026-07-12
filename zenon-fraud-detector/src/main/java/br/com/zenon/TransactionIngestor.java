package br.com.zenon;
import javax.swing.text.html.Option;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;
import java.util.Objects;
import java.util.Optional;


public class TransactionIngestor {
    public List<Transaction> read(String filename){
        Path path = Path.of(filename);
        try{
           List<String> lines =  Files.readAllLines(path);
           return lines.stream()
                   .skip(1)
                   .limit(1000)
                   .map(this::parseTransaction)
                   .filter(Optional::isPresent)
                   .map(Optional::get)
                   .toList();
        }catch (Exception ex){
            throw new RuntimeException("File read error: "+ filename, ex);
        }
    }

    public Optional<Transaction> parseTransaction(String line){
        try{
            String[] chunks = line.split(",");
            TransactionCustomer origin = new TransactionCustomer(chunks[3], new BigDecimal(chunks[4]),new BigDecimal(chunks[5]));
            TransactionCustomer recipient = new TransactionCustomer(chunks[6], new BigDecimal(chunks[7]),new BigDecimal(chunks[8]));

            TransactionType transactionType = TransactionType.valueOf(chunks[1]);

//            if (chunks[2].isEmpty() || chunks[2] == null) throw new IllegalArgumentException("Empty amount");
            BigDecimal amount = new BigDecimal(chunks[2]);

            boolean valor = "1".equals(chunks[9]);
            boolean valor2 = "1".equals(chunks[10]);

            return Optional.of(new Transaction(Integer.parseInt(chunks[0]), transactionType, amount, origin, recipient, valor, valor2));

        }catch (NumberFormatException ex){
            System.err.println("Amount não pode ser vazio ou null: " + line + " | " + ex);
            return Optional.empty();
        }catch (Exception ex){
            System.err.println("File read error: " + line + " | " + ex);
            return Optional.empty();
        }

    }
}
