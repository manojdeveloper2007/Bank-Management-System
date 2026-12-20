package model.transaction;

public class Transfer extends Transaction {
    public Transfer(int toAccount, int fromAccount, float transactionAmount, String transactionType) {
        super(toAccount, fromAccount, transactionAmount, "transfer");
    }
}
