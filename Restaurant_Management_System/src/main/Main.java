package main;

import javax.swing.SwingUtilities;
import ui.RestaurantManagementGUI;

public class Main {
    public static void main(String[] args) {

        SwingUtilities.invokeLater(() -> {
            new RestaurantManagementGUI();
        });

    }
}