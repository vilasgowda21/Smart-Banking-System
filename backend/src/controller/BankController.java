package controller;

import com.sun.net.httpserver.HttpExchange;
import com.sun.net.httpserver.HttpServer;

import database.FileDatabase;
import model.Transaction;
import model.User;
import service.BankService;

import java.io.InputStream;
import java.io.OutputStream;
import java.net.InetSocketAddress;
import java.util.ArrayList;
import java.util.Scanner;

public class BankController {

    private BankService bankService =
            new BankService();

    private User loggedInUser = null;

    public void startServer() {

        try {

            HttpServer server =
                    HttpServer.create(
                            new InetSocketAddress(8080),
                            0
                    );

            // TEST API
            server.createContext(
                    "/test",
                    exchange -> {

                        sendResponse(
                                exchange,
                                "Bank Server Running"
                        );
                    }
            );

            // REGISTER API
            server.createContext(
                    "/register",
                    exchange -> {

                        if(exchange.getRequestMethod()
                                .equalsIgnoreCase("POST")) {

                            String requestData =
                                    getRequestData(exchange);

                            String[] data =
                                    requestData.split(",");

                            String username =
                                    data[0];

                            String password =
                                    data[1];

                            boolean success =
                                    bankService.registerUser(
                                            username,
                                            password
                                    );

                            if(success) {

                                sendResponse(
                                        exchange,
                                        "Registration Successful"
                                );

                            } else {

                                sendResponse(
                                        exchange,
                                        "Registration Failed"
                                );
                            }
                        }
                    }
            );

            // LOGIN API
            server.createContext(
                    "/login",
                    exchange -> {

                        if(exchange.getRequestMethod()
                                .equalsIgnoreCase("POST")) {

                            String requestData =
                                    getRequestData(exchange);

                            String[] data =
                                    requestData.split(",");

                            String username =
                                    data[0];

                            String password =
                                    data[1];

                            User user =
                                    bankService.loginUser(
                                            username,
                                            password
                                    );

                            if(user != null) {

                                loggedInUser = user;

                                sendResponse(
                                        exchange,
                                        "Login Successful"
                                );

                            } else {

                                sendResponse(
                                        exchange,
                                        "Invalid Credentials"
                                );
                            }
                        }
                    }
            );

            // DEPOSIT API
            server.createContext(
                    "/deposit",
                    exchange -> {

                        if(exchange.getRequestMethod()
                                .equalsIgnoreCase("POST")) {

                            if(loggedInUser == null) {

                                sendResponse(
                                        exchange,
                                        "Please Login First"
                                );

                                return;
                            }

                            String requestData =
                                    getRequestData(exchange);

                            double amount =
                                    Double.parseDouble(
                                            requestData
                                    );

                            boolean success =
                                    bankService.deposit(
                                            loggedInUser,
                                            amount
                                    );

                            if(success) {

                                sendResponse(
                                        exchange,
                                        "Deposit Successful"
                                );

                            } else {

                                sendResponse(
                                        exchange,
                                        "Deposit Failed"
                                );
                            }
                        }
                    }
            );

            // WITHDRAW API
            server.createContext(
                    "/withdraw",
                    exchange -> {

                        if(exchange.getRequestMethod()
                                .equalsIgnoreCase("POST")) {

                            if(loggedInUser == null) {

                                sendResponse(
                                        exchange,
                                        "Please Login First"
                                );

                                return;
                            }

                            String requestData =
                                    getRequestData(exchange);

                            double amount =
                                    Double.parseDouble(
                                            requestData
                                    );

                            boolean success =
                                    bankService.withdraw(
                                            loggedInUser,
                                            amount
                                    );

                            if(success) {

                                sendResponse(
                                        exchange,
                                        "Withdrawal Successful"
                                );

                            } else {

                                sendResponse(
                                        exchange,
                                        "Insufficient Balance"
                                );
                            }
                        }
                    }
            );

            // BALANCE API
            server.createContext(
                    "/balance",
                    exchange -> {

                        if(exchange.getRequestMethod()
                                .equalsIgnoreCase("GET")) {

                            if(loggedInUser == null) {

                                sendResponse(
                                        exchange,
                                        "Please Login First"
                                );

                                return;
                            }

                            sendResponse(
                                    exchange,
                                    "Current Balance : "
                                    + loggedInUser.getBalance()
                            );
                        }
                    }
            );

            // TRANSACTIONS API
            server.createContext(
                    "/transactions",
                    exchange -> {

                        if(exchange.getRequestMethod()
                                .equalsIgnoreCase("GET")) {

                            if(loggedInUser == null) {

                                sendResponse(
                                        exchange,
                                        "Please Login First"
                                );

                                return;
                            }

                            ArrayList<Transaction>
                                    transactions =
                                    FileDatabase
                                    .getAllTransactions();

                            StringBuilder response =
                                    new StringBuilder();

                            for(Transaction transaction
                                    : transactions) {

                                if(transaction
                                        .getUsername()
                                        .equals(
                                                loggedInUser
                                                .getUsername()
                                        )) {

                                    response.append(
                                            transaction
                                            .getType()
                                    );

                                    response.append(
                                            " : "
                                    );

                                    response.append(
                                            transaction
                                            .getAmount()
                                    );

                                    response.append(
                                            "\n"
                                    );
                                }
                            }

                            sendResponse(
                                    exchange,
                                    response.toString()
                            );
                        }
                    }
            );

            server.setExecutor(null);

            server.start();

            System.out.println(
                    "Server Started On Port 8080"
            );

        } catch (Exception e) {

            e.printStackTrace();
        }
    }

    // READ REQUEST DATA
    private String getRequestData(
            HttpExchange exchange
    ) {

        try {

            InputStream inputStream =
                    exchange.getRequestBody();

            Scanner scanner =
                    new Scanner(inputStream);

            scanner.useDelimiter("\\A");

            String data =
                    scanner.hasNext()
                            ? scanner.next()
                            : "";

            scanner.close();

            return data;

        } catch (Exception e) {

            e.printStackTrace();
        }

        return "";
    }

    // SEND RESPONSE
    private void sendResponse(
            HttpExchange exchange,
            String response
    ) {

        try {

            // ENABLE CORS
            exchange.getResponseHeaders().add(
                    "Access-Control-Allow-Origin",
                    "*"
            );

            exchange.getResponseHeaders().add(
                    "Access-Control-Allow-Methods",
                    "GET, POST, OPTIONS"
            );

            exchange.getResponseHeaders().add(
                    "Access-Control-Allow-Headers",
                    "*"
            );

            exchange.sendResponseHeaders(
                    200,
                    response.length()
            );

            OutputStream outputStream =
                    exchange.getResponseBody();

            outputStream.write(
                    response.getBytes()
            );

            outputStream.close();

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}