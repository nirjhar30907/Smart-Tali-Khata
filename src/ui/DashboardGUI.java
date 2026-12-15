
package ui;

import javax.swing.*;
import java.awt.*;

import model.Transaction;
import service.TransactionService;
import storage.FileManager;

public class DashboardGUI extends JFrame {

    public DashboardGUI() {

        setTitle("Smart Tali Khata");
        setSize(700, 550);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new GridLayout(6, 1, 10, 10));

        JLabel title = new JLabel(
            "SMART TALI KHATA",
            SwingConstants.CENTER
        );

        title.setFont(new Font("Arial", Font.BOLD, 28));

        JButton customerBtn = new JButton("Customer Management");
        JButton transactionBtn = new JButton("Transaction Management");
        JButton dueBtn = new JButton("View Total Due");
        JButton reportBtn = new JButton("Customer Due Report");
        JButton exitBtn = new JButton("Exit");

        panel.add(title);
        panel.add(customerBtn);
        panel.add(transactionBtn);
        panel.add(dueBtn);
        panel.add(reportBtn);
        panel.add(exitBtn);

        add(panel);

        customerBtn.addActionListener(e -> {
            new CustomerGUI();
        });

        transactionBtn.addActionListener(e -> {
            new TransactionGUI();
        });

        dueBtn.addActionListener(e -> {

            TransactionService service = new TransactionService();

            for (Transaction t : FileManager.loadTransactions()) {
                service.addTransaction(t);
            }

            double totalDue = service.getTotalDue();

            JOptionPane.showMessageDialog(
                this,
                "Total Due: " + totalDue,
                "Total Due Report",
                JOptionPane.INFORMATION_MESSAGE
            );
        });

        reportBtn.addActionListener(e -> {
            new CustomerDueReportGUI();
        });

        exitBtn.addActionListener(e -> {
            System.exit(0);
        });

        setVisible(true);
    }
}
