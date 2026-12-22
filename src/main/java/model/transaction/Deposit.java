package model.transaction;

public class Deposit extends Transaction {

    public Deposit(long toAccount, float transactionAmount) {
        super(toAccount,transactionAmount, "deposit");
    }
}
