import java.io.FileWriter;
import java.io.PrintWriter;

public class SummaryCsvWriter {


    public static void writeSummary(String filePath,
                                    int total,
                                    int success,
                                    int duplicates) {

        try (PrintWriter pw = new PrintWriter(new FileWriter(filePath))) {

            pw.println("total_transactions,processed_successfully,duplicates_blocked");
            pw.println(total + "," + success + "," + duplicates);

        } catch (Exception e) {
            e.printStackTrace();
        }
    }

}

