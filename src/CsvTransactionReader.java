import java.io.BufferedReader;
import java.io.FileReader;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class CsvTransactionReader {

    public static List<Transaction> readCsv(String filePath) {
        List<Transaction> transactions = new ArrayList<>();

        try (BufferedReader br = new BufferedReader(new FileReader(filePath))) {
            String line;
            br.readLine(); // skip header

            while ((line = br.readLine()) != null) {
                String[] data = line.split(",");

                Transaction txn = new Transaction(
                        data[0],
                        data[1],
                        Double.parseDouble(data[2]),
                        data[3],
                        LocalDateTime.parse(data[4])
                );
                transactions.add(txn);
            }
        } catch (Exception e) {
            e.printStackTrace();
        }

        return transactions;
    }
}
