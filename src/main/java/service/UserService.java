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
}