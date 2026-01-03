import java.io.FileWriter;
import java.io.PrintWriter;
import java.util.List;

public class CsvResultWriter {

    public static void writeResults(String filePath, List<String[]> rows) {

        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) {

            pw.println("transaction_id,user_id,amount,merchant,timestamp,status");

            for (String[] row : rows) {
                pw.println(String.join(",", row));
            }

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
