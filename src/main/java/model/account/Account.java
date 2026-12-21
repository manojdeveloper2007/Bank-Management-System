package model.account;

public abstract class Account {
    private float initialBalance;
    private String accountType;

    public Account(float initialBalance , String accountType) {
        this.accountType = accountType;
        this.initialBalance = initialBalance;
    }

    public float getInitialBalance() {
        return initialBalance;
    }

    public void setInitialBalance(float initialBalance) {
        this.initialBalance = initialBalance;
    }

    public String getAccountType() {
        return accountType;
    }

    public void setAccountType(String accountType) {
        this.accountType = accountType;
    }
}
