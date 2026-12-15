
package main;

import javax.swing.SwingUtilities;
import ui.DashboardGUI;

public class Main {

    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            DashboardGUI dashboard = new DashboardGUI();
        });

    }
}
