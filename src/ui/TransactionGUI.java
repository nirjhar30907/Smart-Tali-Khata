
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import model.Transaction;
import service.TransactionService;
import storage.FileManager;

public class TransactionGUI extends JFrame {

    private JTextField idField, customerIdField;
    private JTextField amountField, descriptionField, dateField;

    private JComboBox<String> typeBox;

    private JTable table;
    private DefaultTableModel model;

    private TransactionService service;

    public TransactionGUI() {

        service = new TransactionService();

        for (Transaction t : FileManager.loadTransactions()) {
            service.addTransaction(t);
        }

        setTitle("Transaction Management");
        setSize(950, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Input Panel
        JPanel inputPanel = new JPanel(new GridLayout(3, 4, 10, 10));
        inputPanel.setBorder(BorderFactory.createEmptyBorder(15, 15, 5, 15));

        idField = new JTextField();
        customerIdField = new JTextField();
        amountField = new JTextField();
        descriptionField = new JTextField();
        dateField = new JTextField();

        typeBox = new JComboBox<>(new String[]{"DUE", "PAYMENT"});

        inputPanel.add(new JLabel("Transaction ID:"));
        inputPanel.add(idField);

        inputPanel.add(new JLabel("Customer ID:"));
        inputPanel.add(customerIdField);

        inputPanel.add(new JLabel("Type:"));
        inputPanel.add(typeBox);

        inputPanel.add(new JLabel("Amount:"));
        inputPanel.add(amountField);

        inputPanel.add(new JLabel("Description:"));
        inputPanel.add(descriptionField);

        inputPanel.add(new JLabel("Date:"));
        inputPanel.add(dateField);

        // Buttons
        JButton addBtn = new JButton("Add Transaction");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton searchBtn = new JButton("Search");
        JButton clearBtn = new JButton("Clear");

        JPanel buttonPanel = new JPanel(new GridLayout(1, 5, 10, 10));
        buttonPanel.setBorder(BorderFactory.createEmptyBorder(5, 15, 15, 15));

        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(searchBtn);
        buttonPanel.add(clearBtn);

        JPanel topPanel = new JPanel(new BorderLayout());
        topPanel.add(inputPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Table
        model = new DefaultTableModel(
            new String[]{
                "Transaction ID",
                "Customer ID",
                "Type",
                "Amount",
                "Description",
                "Date"
            }, 0
        );

        table = new JTable(model);
        table.setRowHeight(25);

        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        refreshTable();

        // ADD
        addBtn.addActionListener(e -> {

            try {
                String id = idField.getText().trim();
                String customerId = customerIdField.getText().trim();
                String type = typeBox.getSelectedItem().toString();
                String description = descriptionField.getText().trim();
                String date = dateField.getText().trim();

                if (id.isEmpty() || customerId.isEmpty()
                        || amountField.getText().trim().isEmpty()) {

                    JOptionPane.showMessageDialog(this,
                        "Required fields are empty!");
                    return;
                }

                double amount = Double.parseDouble(amountField.getText());

                if (amount <= 0) {
                    JOptionPane.showMessageDialog(this,
                        "Amount must be positive!");
                    return;
                }

                if (findTransaction(id) != null) {
                    JOptionPane.showMessageDialog(this,
                        "Transaction ID Already Exists!");
                    return;
                }

                Transaction t = new Transaction(
                    id, customerId, type, amount, description, date
                );

                service.addTransaction(t);

                saveData();
                refreshTable();
                clearFields();

                JOptionPane.showMessageDialog(this,
                    "Transaction Added Successfully!");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Enter a valid amount!");
            }
        });

        // UPDATE
        updateBtn.addActionListener(e -> {

            try {
                Transaction t = findTransaction(idField.getText().trim());

                if (t == null) {
                    JOptionPane.showMessageDialog(this,
                        "Transaction Not Found!");
                    return;
                }

                double amount = Double.parseDouble(amountField.getText());

                if (amount <= 0) {
                    JOptionPane.showMessageDialog(this,
                        "Amount must be positive!");
                    return;
                }

                t.setCustomerId(customerIdField.getText().trim());
                t.setType(typeBox.getSelectedItem().toString());
                t.setAmount(amount);
                t.setDescription(descriptionField.getText().trim());
                t.setDate(dateField.getText().trim());

                saveData();
                refreshTable();

                JOptionPane.showMessageDialog(this,
                    "Transaction Updated!");

            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this,
                    "Enter a valid amount!");
            }
        });

        // DELETE
        deleteBtn.addActionListener(e -> {

            Transaction t = findTransaction(idField.getText().trim());

            if (t != null) {

                service.getAllTransactions().remove(t);

                saveData();
                refreshTable();
                clearFields();

                JOptionPane.showMessageDialog(this,
                    "Transaction Deleted!");

            } else {
                JOptionPane.showMessageDialog(this,
                    "Transaction Not Found!");
            }
        });

        // SEARCH
        searchBtn.addActionListener(e -> {

            Transaction t = findTransaction(idField.getText().trim());

            if (t != null) {

                customerIdField.setText(t.getCustomerId());
                typeBox.setSelectedItem(t.getType());
                amountField.setText(String.valueOf(t.getAmount()));
                descriptionField.setText(t.getDescription());
                dateField.setText(t.getDate());

            } else {
                JOptionPane.showMessageDialog(this,
                    "Transaction Not Found!");
            }
        });

        // CLEAR
        clearBtn.addActionListener(e -> clearFields());

        // Table Selection
        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = table.getSelectedRow();

                if (row >= 0) {

                    idField.setText(model.getValueAt(row, 0).toString());
                    customerIdField.setText(model.getValueAt(row, 1).toString());
                    typeBox.setSelectedItem(model.getValueAt(row, 2).toString());
                    amountField.setText(model.getValueAt(row, 3).toString());
                    descriptionField.setText(model.getValueAt(row, 4).toString());
                    dateField.setText(model.getValueAt(row, 5).toString());
                }
            }
        });

        setVisible(true);
    }

    // Find Transaction
    private Transaction findTransaction(String id) {

        for (Transaction t : service.getAllTransactions()) {

            if (t.getTransactionId().equalsIgnoreCase(id)) {
                return t;
            }
        }

        return null;
    }

    // Save Data
    private void saveData() {
        FileManager.saveTransactions(service.getAllTransactions());
    }

    // Refresh Table
    private void refreshTable() {

        model.setRowCount(0);

        for (Transaction t : service.getAllTransactions()) {

            model.addRow(new Object[]{
                t.getTransactionId(),
                t.getCustomerId(),
                t.getType(),
                t.getAmount(),
                t.getDescription(),
                t.getDate()
            });
        }
    }

    // Clear Fields
    private void clearFields() {

        idField.setText("");
        customerIdField.setText("");
        amountField.setText("");
        descriptionField.setText("");
        dateField.setText("");

        typeBox.setSelectedIndex(0);
        table.clearSelection();
    }
}
