package model.transaction;

public class Transfer extends Transaction {
    public Transfer(long toAccount,long from_account, float transactionAmount) {
        super(toAccount,from_account, transactionAmount, "transfer");
    }
}
