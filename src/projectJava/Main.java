package projectJava;
import javax.swing.*;

public class Main {  
    public static void main(String[] args) {
        // SwingUtilities.invokeLater ensures GUI runs on Event Dispatch Thread
        SwingUtilities.invokeLater(() -> {
            try {
                // Set system look and feel for native appearance
                UIManager.setLookAndFeel(UIManager.getSystemLookAndFeelClassName());
            } catch (Exception e) {
                // Print error if look and feel setting fails
                e.printStackTrace();
            }
            //display the PharmacyInventory GUI window
            new PharmacyInventoryGUI();
        });
    }
}