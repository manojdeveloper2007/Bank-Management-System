package model.transaction;

public class Deposit extends Transaction {

    public Deposit(long toAccount, long fromAccount, float transactionAmount) {
        super(toAccount, fromAccount, transactionAmount, "deposit");
    }
}
