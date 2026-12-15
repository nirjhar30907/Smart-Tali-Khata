
package storage;

import java.io.*;
import java.util.ArrayList;

import model.Customer;
import model.Transaction;

public class FileManager {

    private static final String FOLDER = "data";
    private static final String CUSTOMER_FILE = "data/customers.dat";
    private static final String TRANSACTION_FILE = "data/transactions.dat";

    // Create data folder
    private static void createFolder() {
        File folder = new File(FOLDER);

        if (!folder.exists()) {
            folder.mkdirs();
        }
    }

    // Save Customer Data
    public static void saveCustomers(ArrayList<Customer> customers) {

        createFolder();

        try {
            ObjectOutputStream out = new ObjectOutputStream(
                    new FileOutputStream(CUSTOMER_FILE));

            out.writeObject(customers);
            out.close();

        } catch (IOException e) {
            System.out.println("Error saving customer data: " + e.getMessage());
        }
    }

    // Load Customer Data
    @SuppressWarnings("unchecked")
    public static ArrayList<Customer> loadCustomers() {

        createFolder();

        File file = new File(CUSTOMER_FILE);

        if (!file.exists()) {
            return new ArrayList<Customer>();
        }

        try {
            ObjectInputStream in = new ObjectInputStream(
                    new FileInputStream(file));

            ArrayList<Customer> customers =
                    (ArrayList<Customer>) in.readObject();

            in.close();

            return customers;

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading customer data: " + e.getMessage());
            return new ArrayList<Customer>();
        }
    }

    // Save Transaction Data
    public static void saveTransactions(ArrayList<Transaction> transactions) {

        createFolder();

        try {
            ObjectOutputStream out = new ObjectOutputStream(
                    new FileOutputStream(TRANSACTION_FILE));

            out.writeObject(transactions);
            out.close();

        } catch (IOException e) {
            System.out.println("Error saving transaction data: " + e.getMessage());
        }
    }

    // Load Transaction Data
    @SuppressWarnings("unchecked")
    public static ArrayList<Transaction> loadTransactions() {

        createFolder();

        File file = new File(TRANSACTION_FILE);

        if (!file.exists()) {
            return new ArrayList<Transaction>();
        }

        try {
            ObjectInputStream in = new ObjectInputStream(
                    new FileInputStream(file));

            ArrayList<Transaction> transactions =
                    (ArrayList<Transaction>) in.readObject();

            in.close();

            return transactions;

        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Error loading transaction data: " + e.getMessage());
            return new ArrayList<Transaction>();
        }
    }
}
