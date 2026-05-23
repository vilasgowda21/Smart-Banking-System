package service;

import database.FileDatabase;
import model.Transaction;
import model.User;
import utils.Validation;

import java.util.ArrayList;

public class BankService {

    private ArrayList<User> users;

    // Constructor
    public BankService() {

        users = FileDatabase.getAllUsers();
    }

    // Register User
    public boolean registerUser(
            String username,
            String password
    ) {

        // Username Validation
        if(!Validation.isValidUsername(username)) {
            return false;
        }

        // Password Validation
        if(!Validation.isValidPassword(password)) {
            return false;
        }

        // Check Existing User
        for(User user : users) {

            if(user.getUsername()
                    .equals(username)) {

                return false;
            }
        }

        // Create New User
        User newUser =
                new User(
                        username,
                        password,
                        0
                );

        users.add(newUser);

        // Save User
        FileDatabase.saveUser(newUser);

        return true;
    }

    // Login User
    public User loginUser(
            String username,
            String password
    ) {

        for(User user : users) {

            if(user.getUsername()
                    .equals(username)
                    &&
                    user.getPassword()
                            .equals(password)) {

                return user;
            }
        }

        return null;
    }

    // Deposit Money
    public boolean deposit(
            User user,
            double amount
    ) {

        // Amount Validation
        if(!Validation.isValidAmount(amount)) {
            return false;
        }

        // Add Balance
        user.deposit(amount);

        // Update Users File
        FileDatabase.updateUsers(users);

        // Create Transaction
        Transaction transaction =
                new Transaction(
                        user.getUsername(),
                        "DEPOSIT",
                        amount
                );

        // Save Transaction
        FileDatabase.saveTransaction(transaction);

        return true;
    }

    // Withdraw Money
    public boolean withdraw(
            User user,
            double amount
    ) {

        // Amount Validation
        if(!Validation.isValidAmount(amount)) {
            return false;
        }

        // Withdraw Balance
        boolean success =
                user.withdraw(amount);

        if(success) {

            // Update Users File
            FileDatabase.updateUsers(users);

            // Create Transaction
            Transaction transaction =
                    new Transaction(
                            user.getUsername(),
                            "WITHDRAW",
                            amount
                    );

            // Save Transaction
            FileDatabase.saveTransaction(
                    transaction
            );
        }

        return success;
    }

    // View User Transactions
    public void viewTransactions(
            User user
    ) {

        ArrayList<Transaction> transactions =
                FileDatabase.getAllTransactions();

        System.out.println(
                "\n===== TRANSACTION HISTORY ====="
        );

        boolean found = false;

        for(Transaction transaction
                : transactions) {

            if(transaction.getUsername()
                    .equals(user.getUsername())) {

                System.out.println(
                        transaction.getType()
                        + " : "
                        + transaction.getAmount()
                );

                found = true;
            }
        }

        if(!found) {

            System.out.println(
                    "No Transactions Found"
            );
        }
    }
}