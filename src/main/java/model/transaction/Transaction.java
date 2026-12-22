package model.transaction;

abstract public class Transaction {
    private long toAccount;
    private long fromAccount;
    private float transactionAmount;
    private String transactionType;

    public Transaction(long toAccount, long fromAccount, float transactionAmount, String transactionType) {
        this.toAccount = toAccount;
        this.fromAccount = fromAccount;
        this.transactionAmount = transactionAmount;
        this.transactionType = transactionType;
    }

    public Transaction(long account_number,float amount,String transactionType) {
        this.toAccount = account_number;
        this.transactionAmount = amount;
        this.transactionType = transactionType;
    }

    public long getToAccount() {
        return toAccount;
    }

    public void setToAccount(long toAccount) {
        this.toAccount = toAccount;
    }

    public long getFromAccount() {
        return fromAccount;
    }

    public void setFromAccount(long fromAccount) {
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
