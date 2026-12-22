import java.sql.SQLException;
import java.util.Scanner;

import model.transaction.Transaction;
import service.AccountService;
import service.TransactionService;
import service.UserService;

public class Main {

    public static void authLayers() throws SQLException {

        Scanner sc = new Scanner(System.in);
        int choice;

        System.out.println("  Welcome to Java Bank of India");
        System.out.println("----------------------------------");

        while (true) {
            System.out.println("1 . Signup");
            System.out.print("2 . Login\nEnter your choice : ");
            choice = sc.nextInt();

            if (choice == 1) {
                int result = UserService.signup();
                if (result != -1) {
                    System.out.println("Create your account ? ");
                    AccountService.createAccount(result);
                    break;
                }
                System.out.println("Please try again to create or login");
            }

            else if (choice == 2) {
                if (UserService.login()) {
                    System.out.println("Login successfully");
                    System.out.println();
                    break;
                }

                else{
                    System.out.println("Login failed");
                    System.out.println();
                }
            }

            else {
                System.out.println("Invalid choice...");
                System.out.println();
            }

        }
    }

    public static void main(String[] args) throws SQLException {

        Scanner sc = new Scanner(System.in);
        int choice;

        authLayers();

        while (true) {
            System.out.println();
            System.out.println("1 . Check Balance");
            System.out.println("2 . Money Transfer");
            System.out.println("3 . Deposit");
            System.out.println("4 . Withdraw");
            System.out.println("5 . Logout");
            System.out.println("6 . Exit");
            System.out.println();
            System.out.print("Enter your choice : ");
            choice = sc.nextInt();

            if(choice == 1) {
                float balance = AccountService.checkBalance();
                if (balance == -1.0f) {
                    System.out.println("Account Number is not exist");
                }

                else {
                    System.out.println("Balance : "+balance);
                }
            }

            else if (choice == 2) {
                // ***** processing *****
                TransactionService.moneyTransfer();
            }

            else if (choice == 3) {
                TransactionService.depositMoney();
            }

            else if (choice == 4) {
                TransactionService.withDrawMoney();
            }

            else if (choice == 5) {
                System.out.println();
                authLayers();
            }

            else if (choice == 6) {
                System.out.println("Thank you !");
                break;
            }

            else {
                System.out.println("Please provide correct option");
            }
        }
    }
}
