import java.time.LocalDateTime;

public class Transaction {
    String transactionId;
    String userId;
    double amount;
    String merchant;
    LocalDateTime timestamp;

    public Transaction(String transactionId, String userId,
                       double amount, String merchant,
                       LocalDateTime timestamp) {
        this.transactionId = transactionId;
        this.userId = userId;
        this.amount = amount;
        this.merchant = merchant;
        this.timestamp = timestamp;
    }
}
