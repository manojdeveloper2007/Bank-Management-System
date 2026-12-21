package model.transaction;

public class Transfer extends Transaction {
    public Transfer(long toAccount, long fromAccount, float transactionAmount) {
        super(toAccount, fromAccount, transactionAmount, "transfer");
    }
}
