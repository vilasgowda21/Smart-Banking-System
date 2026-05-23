package model;

public class User {

    private String username;
    private String password;
    private double balance;

    // Constructor
    public User(String username,
                String password,
                double balance) {

        this.username = username;
        this.password = password;
        this.balance = balance;
    }

    // Getter Methods
    public String getUsername() {
        return username;
    }

    public String getPassword() {
        return password;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit Method
    public void deposit(double amount) {
        balance = balance + amount;
    }

    // Withdraw Method
    public boolean withdraw(double amount) {

        if(amount > balance) {
            return false;
        }

        balance = balance - amount;
        return true;
    }

    // Convert Object to String
    @Override
    public String toString() {
        return username + "," +
                password + "," +
                balance;
    }
}