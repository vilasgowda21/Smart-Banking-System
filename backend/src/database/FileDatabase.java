package database;

import model.User;
import model.Transaction;

import java.io.*;
import java.util.ArrayList;

public class FileDatabase {

    // User File Path
    private static final String USER_FILE =
            "../data/users.txt";

    // Transaction File Path
    private static final String TRANSACTION_FILE =
            "../data/transactions.txt";

    // Save New User
    public static void saveUser(User user) {

        try {

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter(
                                    USER_FILE,
                                    true
                            )
                    );

            writer.write(user.toString());

            writer.newLine();

            writer.close();

        } catch (Exception e) {

            System.out.println(
                    "Error Saving User"
            );

            e.printStackTrace();
        }
    }

    // Read All Users
    public static ArrayList<User> getAllUsers() {

        ArrayList<User> users =
                new ArrayList<>();

        try {

            File file =
                    new File(USER_FILE);

            // Create file if not exists
            if(!file.exists()) {

                file.createNewFile();
            }

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(file)
                    );

            String line;

            while((line = reader.readLine()) != null) {

                // Skip Empty Line
                if(line.trim().isEmpty()) {
                    continue;
                }

                String[] data =
                        line.split(",");

                String username =
                        data[0];

                String password =
                        data[1];

                double balance =
                        Double.parseDouble(
                                data[2]
                        );

                User user =
                        new User(
                                username,
                                password,
                                balance
                        );

                users.add(user);
            }

            reader.close();

        } catch (Exception e) {

            System.out.println(
                    "Error Reading Users"
            );

            e.printStackTrace();
        }

        return users;
    }

    // Update All Users
    public static void updateUsers(
            ArrayList<User> users
    ) {

        try {

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter(
                                    USER_FILE
                            )
                    );

            // Rewrite All Users
            for(User user : users) {

                writer.write(
                        user.toString()
                );

                writer.newLine();
            }

            writer.close();

        } catch (Exception e) {

            System.out.println(
                    "Error Updating Users"
            );

            e.printStackTrace();
        }
    }

    // Save Transaction
    public static void saveTransaction(
            Transaction transaction
    ) {

        try {

            BufferedWriter writer =
                    new BufferedWriter(
                            new FileWriter(
                                    TRANSACTION_FILE,
                                    true
                            )
                    );

            writer.write(
                    transaction.toString()
            );

            writer.newLine();

            writer.close();

        } catch (Exception e) {

            System.out.println(
                    "Error Saving Transaction"
            );

            e.printStackTrace();
        }
    }

    // Read All Transactions
    public static ArrayList<Transaction>
    getAllTransactions() {

        ArrayList<Transaction> transactions =
                new ArrayList<>();

        try {

            File file =
                    new File(
                            TRANSACTION_FILE
                    );

            // Create file if not exists
            if(!file.exists()) {

                file.createNewFile();
            }

            BufferedReader reader =
                    new BufferedReader(
                            new FileReader(file)
                    );

            String line;

            while((line = reader.readLine()) != null) {

                // Skip Empty Line
                if(line.trim().isEmpty()) {
                    continue;
                }

                String[] data =
                        line.split(",");

                String username =
                        data[0];

                String type =
                        data[1];

                double amount =
                        Double.parseDouble(
                                data[2]
                        );

                Transaction transaction =
                        new Transaction(
                                username,
                                type,
                                amount
                        );

                transactions.add(
                        transaction
                );
            }

            reader.close();

        } catch (Exception e) {

            System.out.println(
                    "Error Reading Transactions"
            );

            e.printStackTrace();
        }

        return transactions;
    }
}