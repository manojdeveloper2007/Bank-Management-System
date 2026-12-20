package model.transaction;

public class Withdraw extends Transaction {
    public Withdraw(int toAccount, int fromAccount, float transactionAmount, String transactionType) {
        super(toAccount, fromAccount, transactionAmount, "withdraw");
    }
}
