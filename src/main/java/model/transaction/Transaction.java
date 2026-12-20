package model.transaction;

abstract public class Transaction {
    private int toAccount;
    private int fromAccount;
    private float transactionAmount;
    private String transactionType;

    public Transaction(int toAccount, int fromAccount, float transactionAmount, String transactionType) {
        this.toAccount = toAccount;
        this.fromAccount = fromAccount;
        this.transactionAmount = transactionAmount;
        this.transactionType = transactionType;
    }

    public int getToAccount() {
        return toAccount;
    }

    public void setToAccount(int toAccount) {
        this.toAccount = toAccount;
    }

    public int getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(int fromAccount) {
        this.fromAccount = fromAccount;
    }

    public float getTransactionAmount() {
        return transactionAmount;
    }

    public void setTransactionAmount(float transactionAmount) {
        this.transactionAmount = transactionAmount;
    }

    public String getTransactionType() {
        return transactionType;
    }

    public void setTransactionType(String transactionType) {
        this.transactionType = transactionType;
    }
}
