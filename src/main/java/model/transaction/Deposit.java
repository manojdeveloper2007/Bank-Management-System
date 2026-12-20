package model.transaction;

public class Deposit extends Transaction {

    public Deposit(int toAccount, int fromAccount, float transactionAmount, String transactionType) {
        super(toAccount, fromAccount, transactionAmount, "deposit");
    }
}
