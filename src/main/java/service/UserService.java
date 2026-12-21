package service;

import model.users.User;
import repository.UserRepo;

import java.sql.SQLException;
import java.util.Scanner;

public class UserService {
    static Scanner sc = new Scanner(System.in);

    public static int signup() throws SQLException {
        System.out.print("Enter Name of the Customer : ");
        String name = sc.nextLine();
        System.out.print("Age : ");
        int age = sc.nextInt();
        System.out.print("Phone Number : ");
        long phoneNumber = sc.nextLong();
        User newUser = new User(name,age,phoneNumber);

//        create a new user
        return UserRepo.createUser(newUser);
    }

    public static boolean login() throws SQLException {
        System.out.print("Enter User ID : ");
        int id = sc.nextInt();
        sc.nextLine();
        System.out.print("Enter User Name : ");
        String name = sc.nextLine();

        return UserRepo.checkLogin(id,name);
    }
}