import java.util.ArrayList;
import java.util.List;

public class PaymentProcessor {

    private List<Transaction> processedTransactions = new ArrayList<>();

    private List<String[]> allResults = new ArrayList<>();
    private List<String[]> duplicateResults = new ArrayList<>();

    private int totalCount = 0;
    private int successCount = 0;
    private int duplicateCount = 0;

    public void process(Transaction txn) {

        totalCount++;

        boolean isDuplicate =
                DuplicateChecker.isDuplicate(txn, processedTransactions);

        String status;

        if (isDuplicate) {
            status = "DUPLICATE_BLOCKED";
            duplicateCount++;

            duplicateResults.add(new String[]{
                    txn.transactionId,
                    txn.userId,
                    String.valueOf(txn.amount),
                    txn.merchant,
                    txn.timestamp.toString(),
                    status
            });

        } else {
            status = "PROCESSED_SUCCESSFULLY";
            successCount++;
            processedTransactions.add(txn);
        }

        allResults.add(new String[]{
                txn.transactionId,
                txn.userId,
                String.valueOf(txn.amount),
                txn.merchant,
                txn.timestamp.toString(),
                status
        });
    }

    public List<String[]> getAllResults() {
        return allResults;
    }

    public List<String[]> getDuplicateResults() {
        return duplicateResults;
    }

    public void printSummary() {
        System.out.println("\n  SUMMARY REPORT");
        System.out.println("---------------------------");
        System.out.println("Total Transactions   : " + totalCount);
        System.out.println("Processed Successfully : " + successCount);
        System.out.println("Duplicates Blocked   : " + duplicateCount);
    }
    public int getTotalCount() {
        return totalCount;
    }

    public int getSuccessCount() {
        return successCount;
    }

    public int getDuplicateCount() {
        return duplicateCount;
    }

}
