package service;

import model.account.Account;
import model.account.CurrentAccount;
import model.account.SavingsAccount;
import repository.AccountRepo;

import java.sql.SQLException;
import java.util.Scanner;

public class AccountService {
    static Scanner sc = new Scanner(System.in);
    public static void createAccount(int id) throws SQLException {
        System.out.print("Enter Initial Balance : ");
        float amount = sc.nextFloat();
        sc.nextLine();
        System.out.print("Account Type : ");
        String acctype = sc.nextLine();

        if (acctype.equals("savings")) {
            Account acc1 = new SavingsAccount(amount);
            long account_number = AccountRepo.accountCreate(acc1,id);

            if (account_number != -1){
                System.out.println("This is your account Number : "+account_number);
            }
        }

        else if (acctype.equals("current")) {
            Account acc2 = new CurrentAccount(amount);
            long account_number = AccountRepo.accountCreate(acc2,id);
            if (account_number != -1){
                System.out.println("This is your account Number : "+account_number);
            }
        }
    }

    public static float checkBalance() throws SQLException {
        System.out.print("Enter your Account Number : ");
        long accountNumber = sc.nextLong();
        return AccountRepo.getBalance(accountNumber);
    }
}
