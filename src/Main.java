import java.util.List;

public class Main {

    public static void main(String[] args) {

        String inputFile = "transactions.csv";
        String outputFile = "output_results.csv";
        String duplicateFile = "duplicate_transactions.csv";
        String summaryFile = "summary_report.csv";

        List<Transaction> transactions =
                CsvTransactionReader.readCsv(inputFile);

        PaymentProcessor processor = new PaymentProcessor();

        for (Transaction txn : transactions) {
            processor.process(txn);
        }

        CsvResultWriter.writeResults(
                outputFile,
                processor.getAllResults()
        );

        CsvResultWriter.writeResults(
                duplicateFile,
                processor.getDuplicateResults()
        );

        SummaryCsvWriter.writeSummary(
                summaryFile,
                processor.getTotalCount(),
                processor.getSuccessCount(),
                processor.getDuplicateCount()
        );

        processor.printSummary();

        System.out.println("\nFiles Generated:");
        System.out.println("📄 " + outputFile);
        System.out.println("📄 " + duplicateFile);
        System.out.println("📄 " + summaryFile);
    }
}
