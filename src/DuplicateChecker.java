import java.time.Duration;
import java.util.List;

public class DuplicateChecker {

    public static boolean isDuplicate(Transaction newTxn,
                                      List<Transaction> processedTxns) {

        long TIME_WINDOW_SECONDS =
                ConfigLoader.getTimeWindowSeconds();

        for (Transaction oldTxn : processedTxns) {

            boolean sameUser = newTxn.userId.equals(oldTxn.userId);
            boolean sameAmount = newTxn.amount == oldTxn.amount;
            boolean sameMerchant = newTxn.merchant.equals(oldTxn.merchant);

            long timeDiff = Math.abs(
                    Duration.between(newTxn.timestamp, oldTxn.timestamp)
                            .getSeconds()
            );

            if (sameUser && sameAmount && sameMerchant
                    && timeDiff <= TIME_WINDOW_SECONDS) {
                return true;
            }
        }
        return false;
    }
}
