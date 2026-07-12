package br.com.zenon;
import java.math.BigDecimal;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.List;


public class TransactionIngestor {
    public List<Transaction> read(String filename){
        Path path = Path.of(filename);
        try{
           List<String> lines =  Files.readAllLines(path);
           return lines.stream()
                   .skip(1)
                   .limit(1000)
                   .map(this::parseTransaction)
                   .toList();

        }catch (Exception ex){
            throw new RuntimeException("File read error: "+ filename, ex);
        }
    }


    public Transaction parseTransaction(String line){

        String[] chunks = line.split(",");
        TransactionCustomer origin = new TransactionCustomer(chunks[3], new BigDecimal(chunks[4]),new BigDecimal(chunks[5]));
        TransactionCustomer recipient = new TransactionCustomer(chunks[6], new BigDecimal(chunks[7]),new BigDecimal(chunks[8]));
        TransactionType transactionType = TransactionType.valueOf(chunks[1]);
        boolean valor = "1".equals(chunks[9]);
        boolean valor2 = "1".equals(chunks[10]);

        return new Transaction(Integer.parseInt(chunks[0]), transactionType, new BigDecimal(chunks[2]), origin, recipient, valor, valor2);
    }
}
