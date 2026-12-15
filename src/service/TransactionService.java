
package service;

import java.util.ArrayList;

import model.Transaction;

public class TransactionService {

    private ArrayList<Transaction> transactions;

    public TransactionService() {
        transactions = new ArrayList<>();
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public ArrayList<Transaction> getAllTransactions() {
        return transactions;
    }

    public ArrayList<Transaction> getCustomerTransactions(String customerId) {

        ArrayList<Transaction> result = new ArrayList<>();

        for (Transaction t : transactions) {

            if (t.getCustomerId().equalsIgnoreCase(customerId)) {
                result.add(t);
            }
        }

        return result;
    }

    public double getCustomerDue(String customerId) {

        double balance = 0;

        for (Transaction t : transactions) {

            if (t.getCustomerId().equalsIgnoreCase(customerId)) {

                if (t.getType().equalsIgnoreCase("DUE")) {
                    balance += t.getAmount();
                }

                else if (t.getType().equalsIgnoreCase("PAYMENT")) {
                    balance -= t.getAmount();
                }
            }
        }

        return balance;
    }

    public double getTotalDue() {

        double total = 0;

        for (Transaction t : transactions) {

            if (t.getType().equalsIgnoreCase("DUE")) {
                total += t.getAmount();
            }

            else if (t.getType().equalsIgnoreCase("PAYMENT")) {
                total -= t.getAmount();
            }
        }

        return total;
    }

    public double getTotalCollection() {

        double total = 0;

        for (Transaction t : transactions) {

            if (t.getType().equalsIgnoreCase("PAYMENT")) {
                total += t.getAmount();
            }
        }

        return total;
    }

    public void deleteCustomerTransactions(String customerId) {

        transactions.removeIf(t ->
            t.getCustomerId().equalsIgnoreCase(customerId)
        );
    }
}

