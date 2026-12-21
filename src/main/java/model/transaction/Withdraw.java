package model.transaction;

public class Withdraw extends Transaction {
    public Withdraw(long toAccount, long fromAccount, float transactionAmount) {
        super(toAccount, fromAccount, transactionAmount, "withdraw");
    }
}
