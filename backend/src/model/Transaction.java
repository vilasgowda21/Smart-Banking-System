package model;

public class Transaction {

    private String username;
    private String type;
    private double amount;

    // Constructor
    public Transaction(String username,
                       String type,
                       double amount) {

        this.username = username;
        this.type = type;
        this.amount = amount;
    }

    public String getUsername() {
        return username;
    }

    public String getType() {
        return type;
    }

    public double getAmount() {
        return amount;
    }

    // Save transaction as text
    @Override
    public String toString() {

        return username + "," +
                type + "," +
                amount;
    }
}