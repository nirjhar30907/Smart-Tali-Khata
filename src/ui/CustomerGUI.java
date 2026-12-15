
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

import model.Customer;
import service.CustomerService;
import storage.FileManager;

public class CustomerGUI extends JFrame {

    private JTextField idField, nameField, phoneField, addressField;
    private JTable table;
    private DefaultTableModel model;
    private CustomerService service;

    public CustomerGUI() {

        service = new CustomerService();

        for (Customer c : FileManager.loadCustomers()) {
            service.addCustomer(c);
        }

        setTitle("Customer Management");
        setSize(900, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLayout(new BorderLayout(10, 10));

        // Input Fields
        JPanel formPanel = new JPanel(new GridLayout(2, 4, 10, 12));

        idField = new JTextField();
        nameField = new JTextField();
        phoneField = new JTextField();
        addressField = new JTextField();

        formPanel.add(new JLabel("Customer ID:"));
        formPanel.add(idField);

        formPanel.add(new JLabel("Name:"));
        formPanel.add(nameField);

        formPanel.add(new JLabel("Phone:"));
        formPanel.add(phoneField);

        formPanel.add(new JLabel("Address:"));
        formPanel.add(addressField);

        // Buttons
        JButton addBtn = new JButton("Add Customer");
        JButton updateBtn = new JButton("Update");
        JButton deleteBtn = new JButton("Delete");
        JButton searchBtn = new JButton("Search");
        JButton clearBtn = new JButton("Clear");

        JPanel buttonPanel = new JPanel(
            new GridLayout(1, 5, 10, 0)
        );

        buttonPanel.add(addBtn);
        buttonPanel.add(updateBtn);
        buttonPanel.add(deleteBtn);
        buttonPanel.add(searchBtn);
        buttonPanel.add(clearBtn);

        // Top Panel
        JPanel topPanel = new JPanel(new BorderLayout(10, 15));

        topPanel.setBorder(
            BorderFactory.createEmptyBorder(15, 15, 10, 15)
        );

        topPanel.add(formPanel, BorderLayout.CENTER);
        topPanel.add(buttonPanel, BorderLayout.SOUTH);

        // Table
        model = new DefaultTableModel(
            new String[]{"ID", "Name", "Phone", "Address"}, 0
        );

        table = new JTable(model);

        table.setRowHeight(28);
        table.setFont(new Font("Arial", Font.PLAIN, 14));
        table.getTableHeader().setFont(
            new Font("Arial", Font.BOLD, 14)
        );

        table.setSelectionMode(
            ListSelectionModel.SINGLE_SELECTION
        );

        // Add Components
        add(topPanel, BorderLayout.NORTH);
        add(new JScrollPane(table), BorderLayout.CENTER);

        refreshTable();

        // Add Customer
        addBtn.addActionListener(e -> {

            String id = idField.getText();
            String name = nameField.getText();
            String phone = phoneField.getText();
            String address = addressField.getText();

            if (id.isEmpty() || name.isEmpty()) {
                JOptionPane.showMessageDialog(this,
                    "ID and Name are required!");
                return;
            }

            Customer c = new Customer(id, name, phone, address);

            if (service.addCustomer(c)) {

                FileManager.saveCustomers(service.getAllCustomers());
                refreshTable();
                clearFields();

                JOptionPane.showMessageDialog(this,
                    "Customer Added Successfully!");

            } else {
                JOptionPane.showMessageDialog(this,
                    "Customer ID Already Exists!");
            }
        });

        // Update Customer
        updateBtn.addActionListener(e -> {

            boolean result = service.updateCustomer(
                idField.getText(),
                nameField.getText(),
                phoneField.getText(),
                addressField.getText()
            );

            if (result) {

                FileManager.saveCustomers(service.getAllCustomers());
                refreshTable();

                JOptionPane.showMessageDialog(this,
                    "Customer Updated!");

            } else {
                JOptionPane.showMessageDialog(this,
                    "Customer Not Found!");
            }
        });

        // Delete Customer
        deleteBtn.addActionListener(e -> {

            boolean result = service.deleteCustomer(idField.getText());

            if (result) {

                FileManager.saveCustomers(service.getAllCustomers());
                refreshTable();
                clearFields();

                JOptionPane.showMessageDialog(this,
                    "Customer Deleted!");

            } else {
                JOptionPane.showMessageDialog(this,
                    "Customer Not Found!");
            }
        });

        // Search Customer
        searchBtn.addActionListener(e -> {

            Customer c = service.searchCustomer(idField.getText());

            if (c != null) {

                nameField.setText(c.getName());
                phoneField.setText(c.getPhone());
                addressField.setText(c.getAddress());

            } else {
                JOptionPane.showMessageDialog(this,
                    "Customer Not Found!");
            }
        });

        // Clear Fields
        clearBtn.addActionListener(e -> clearFields());

        // Table Selection
        table.getSelectionModel().addListSelectionListener(e -> {

            if (!e.getValueIsAdjusting()) {

                int row = table.getSelectedRow();

                if (row >= 0) {

                    idField.setText(model.getValueAt(row, 0).toString());
                    nameField.setText(model.getValueAt(row, 1).toString());
                    phoneField.setText(model.getValueAt(row, 2).toString());
                    addressField.setText(model.getValueAt(row, 3).toString());
                }
            }
        });

        setVisible(true);
    }

    // Refresh Table
    private void refreshTable() {

        model.setRowCount(0);

        for (Customer c : service.getAllCustomers()) {

            model.addRow(new Object[]{
                c.getCustomerId(),
                c.getName(),
                c.getPhone(),
                c.getAddress()
            });
        }
    }

    // Clear Fields
    private void clearFields() {

        idField.setText("");
        nameField.setText("");
        phoneField.setText("");
        addressField.setText("");
    }
}
