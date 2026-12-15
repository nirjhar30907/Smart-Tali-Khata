
package ui;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;
import java.util.HashMap;

import model.Customer;
import model.Transaction;
import storage.FileManager;

public class CustomerDueReportGUI extends JFrame {

    public CustomerDueReportGUI() {

        setTitle("Customer Wise Due Report");
        setSize(850, 450);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        String[] columns = {
            "Customer ID",
            "Customer Name",
            "Total Due",
            "Total Payment",
            "Remaining Due"
        };

        DefaultTableModel model =
            new DefaultTableModel(columns, 0);

        JTable table = new JTable(model);
        table.setRowHeight(30);

        HashMap<String, Double> dueMap = new HashMap<>();
        HashMap<String, Double> paymentMap = new HashMap<>();

        // Calculate Due and Payment
        for (Transaction t : FileManager.loadTransactions()) {

            String customerId = t.getCustomerId();

            if (t.getType().equalsIgnoreCase("DUE")) {

                dueMap.put(customerId,
                    dueMap.getOrDefault(customerId, 0.0)
                    + t.getAmount());

            } else if (t.getType().equalsIgnoreCase("PAYMENT")) {

                paymentMap.put(customerId,
                    paymentMap.getOrDefault(customerId, 0.0)
                    + t.getAmount());
            }
        }

        double grandDue = 0;
        double grandPayment = 0;
        double grandRemaining = 0;

        // Display Customer Wise Report
        for (Customer c : FileManager.loadCustomers()) {

            String id = c.getCustomerId();

            double due = dueMap.getOrDefault(id, 0.0);
            double payment = paymentMap.getOrDefault(id, 0.0);
            double remaining = due - payment;

            model.addRow(new Object[] {
                id,
                c.getName(),
                due,
                payment,
                remaining
            });

            grandDue += due;
            grandPayment += payment;
            grandRemaining += remaining;
        }

        JLabel totalLabel = new JLabel(
            "Total Due: " + grandDue
            + "     Total Payment: " + grandPayment
            + "     Remaining Due: " + grandRemaining,
            SwingConstants.CENTER
        );

        totalLabel.setFont(
            new Font("Arial", Font.BOLD, 15)
        );

        add(new JScrollPane(table), BorderLayout.CENTER);
        add(totalLabel, BorderLayout.SOUTH);

        setVisible(true);
    }
}
