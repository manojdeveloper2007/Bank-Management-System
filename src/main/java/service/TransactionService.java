package service;

import model.transaction.Deposit;
import model.transaction.Transaction;
import model.transaction.Transfer;
import model.transaction.Withdraw;
import repository.TransactionRepo;

import java.sql.SQLException;
import java.util.Scanner;

public class TransactionService {
    static Scanner sc = new Scanner(System.in);

    public static void moneyTransfer() throws SQLException {
        System.out.print("Enter your Account Number : ");
        long from_acc_number = sc.nextLong();
        System.out.print("Enter reciever Account Number : ");
        long to_acc_number = sc.nextLong();
        System.out.print("Enter Amount : ");
        float amount = sc.nextFloat();

        Transaction trans = new Transfer(to_acc_number,from_acc_number,amount);
        TransactionRepo.transferMoney(trans);
    }

    public static void depositMoney() throws SQLException {
        System.out.print("Enter Account Number : ");
        long account_number = sc.nextLong();
        System.out.print("Amount to deposit : ");
        float amount = sc.nextFloat();
        Transaction dep = new Deposit(account_number,amount);

        TransactionRepo.depositMoney(dep);

    }

    public static void withDrawMoney() {
        System.out.print("Enter Account Number : ");
        long account_number = sc.nextLong();
        System.out.print("Amount to withdraw : ");
        float amount = sc.nextFloat();
        Transaction dep = new Withdraw(account_number,amount);
        TransactionRepo.withDraw(dep);
    }

}
