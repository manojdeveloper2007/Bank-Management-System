package model.transaction;

public class Withdraw extends Transaction {
    public Withdraw(long toAccount,float transactionAmount) {
        super(toAccount, transactionAmount, "withdraw");
    }
}
