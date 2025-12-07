package projectJava;
import javax.swing.*;              // Import Swing components
import javax.swing.table.DefaultTableModel; // Import table model
import java.awt.*;                 // Import AWT components
import java.util.ArrayList;       // Import ArrayList

public class PharmacyInventoryGUI extends JFrame {
	private static final long serialVersionUID = 1L;
    // Private instance variables for GUI components
    private InventoryManager inventoryManager;  // Business logic manager
    private JTable medicineTable;               // Table to display medicines
    private DefaultTableModel tableModel;      // Table model for data
    private JTextField searchField;            // Text field for search input
    private JComboBox<String> searchTypeCombo; // Dropdown for search type
    private JLabel totalValueLabel;            // Label for status information
    
    // Constructor to initialize the GUI
    public PharmacyInventoryGUI() {
        inventoryManager = new InventoryManager(); // Create inventory manager
        initializeGUI();   // Initialize GUI components
        refreshTable();    // Load data into table
        setVisible(true);  // Make window visible
    }
    
    // Method to initialize GUI components and layout
    private void initializeGUI() {
        setTitle("Pharmacy Inventory Management System"); // Set window title
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);   // Set close operation
        setLayout(new BorderLayout());                     // Set layout manager
        setSize(1000, 700);                               // Set window size
        setLocationRelativeTo(null);                      // Center window on screen
        
        // Create menu bar
        createMenuBar();
        
        // Create main panel with border layout
        JPanel mainPanel = new JPanel(new BorderLayout());
        
        // Create search panel and add to top
        JPanel searchPanel = createSearchPanel();
        mainPanel.add(searchPanel, BorderLayout.NORTH);
        
        // Create table and add to center
        createTable();
        JScrollPane scrollPane = new JScrollPane(medicineTable); // Add scrolling
        mainPanel.add(scrollPane, BorderLayout.CENTER);
        
        // Create button panel and add to bottom
        JPanel buttonPanel = createButtonPanel();
        mainPanel.add(buttonPanel, BorderLayout.SOUTH);
        
        // Add main panel to frame center
        add(mainPanel, BorderLayout.CENTER);
        
        // Create status panel and add to bottom
        JPanel statusPanel = createStatusPanel();
        add(statusPanel, BorderLayout.SOUTH);
    }
    
    // Method to create menu bar with menus and menu items
    private void createMenuBar() {
        JMenuBar menuBar = new JMenuBar(); // Create menu bar
        
        
        // Medicine Menu
        JMenu medicineMenu = new JMenu("Medicine");             // Create Medicine menu
        JMenuItem addItem = new JMenuItem("Add Medicine");      // Create Add menu item
        JMenuItem updateItem = new JMenuItem("Update Medicine"); // Create Update menu item
        JMenuItem deleteItem = new JMenuItem("Delete Medicine"); // Create Delete menu item
        
        // Add action listeners to menu items
        addItem.addActionListener(e -> showAddMedicineDialog());    // Show add dialog
        updateItem.addActionListener(e -> showUpdateMedicineDialog()); // Show update dialog
        deleteItem.addActionListener(e -> deleteMedicine());       // Delete selected medicine
        
        // Add items to medicine menu
        medicineMenu.add(addItem);
        medicineMenu.add(updateItem);
        medicineMenu.add(deleteItem);
        
        // Reports Menu
        JMenu reportsMenu = new JMenu("Reports");                    // Create Reports menu
        JMenuItem lowStockItem = new JMenuItem("Low Stock Report");  // Create Low Stock item
        JMenuItem inventoryValueItem = new JMenuItem("Total Inventory Value"); // Create Total Inventory Value item
        
        // Add action listeners to report items
        lowStockItem.addActionListener(e -> showLowStockReport());   // Show low stock report
        inventoryValueItem.addActionListener(e -> showInventoryValue()); // Show inventory value
        
        // Add items to reports menu
        reportsMenu.add(lowStockItem);
        reportsMenu.add(inventoryValueItem);
        
        // Help Menu
        JMenu helpMenu = new JMenu("Help");              // Create Help menu
        JMenuItem aboutItem = new JMenuItem("About");    // Create About menu item
        aboutItem.addActionListener(e -> showAboutDialog()); // Show about dialog
        helpMenu.add(aboutItem);                         // Add item to menu
        
        // Add all menus to menu bar
        menuBar.add(medicineMenu);
        menuBar.add(reportsMenu);
        menuBar.add(helpMenu);
        
        setJMenuBar(menuBar); // Set menu bar to frame
    }
    
    // Method to create search panel with search components
    private JPanel createSearchPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT)); // Create panel with flow layout
        panel.setBorder(BorderFactory.createTitledBorder("Search")); // Add titled border
        
        panel.add(new JLabel("Search by:")); // Add label
        // Create dropdown with search options
        searchTypeCombo = new JComboBox<>(new String[]{"Name", "Category", "ID"});
        panel.add(searchTypeCombo); // Add dropdown to panel
        
        searchField = new JTextField(20); // Create text field with 20 columns
        panel.add(searchField);           // Add text field to panel
        
        JButton searchButton = new JButton("Search");        // Create search button
        searchButton.addActionListener(e -> performSearch()); // Add search action
        panel.add(searchButton);                             // Add button to panel
        
        JButton showAllButton = new JButton("Show All");      // Create show all button
        showAllButton.addActionListener(e -> refreshTable()); // Add refresh action
        panel.add(showAllButton);                            // Add button to panel
        
        return panel; // Return completed panel
    }
    
    // Method to create table for displaying medicines
    private void createTable() {
        // Define column headers
        String[] columnNames = {"Medicine ID", "Name", "Category", "Price (RM)", "Quantity", "Expiry Date", "Manufacturer"};
        // Create table model with column names and 0 rows
        tableModel = new DefaultTableModel(columnNames, 0) {
            private static final long serialVersionUID = 1L;
            
            @Override
            public boolean isCellEditable(int row, int column) {
                return false; // Make all cells non-editable
            }
        };
        
        medicineTable = new JTable(tableModel);                     // Create table with model
        medicineTable.setSelectionMode(ListSelectionModel.SINGLE_SELECTION); // Allow single selection
        medicineTable.getTableHeader().setReorderingAllowed(false); // Disable column reordering
        
        // Set preferred column widths for better appearance
        medicineTable.getColumnModel().getColumn(0).setPreferredWidth(80);   // Medicine ID
        medicineTable.getColumnModel().getColumn(1).setPreferredWidth(150);  // Name
        medicineTable.getColumnModel().getColumn(2).setPreferredWidth(100);  // Category
        medicineTable.getColumnModel().getColumn(3).setPreferredWidth(80);   // Price
        medicineTable.getColumnModel().getColumn(4).setPreferredWidth(80);   // Quantity
        medicineTable.getColumnModel().getColumn(5).setPreferredWidth(100);  // Expiry Date
        medicineTable.getColumnModel().getColumn(6).setPreferredWidth(150);  // Manufacturer
    }
    
    // Method to create button panel with action buttons
    private JPanel createButtonPanel() {
        JPanel panel = new JPanel(new FlowLayout()); // Create panel with flow layout
        
        // Create action buttons
        JButton addButton = new JButton("Add Medicine");
        JButton updateButton = new JButton("Update Medicine");
        JButton deleteButton = new JButton("Delete Medicine");

        
        // Add action listeners to buttons
        addButton.addActionListener(e -> showAddMedicineDialog());    // Show add dialog
        updateButton.addActionListener(e -> showUpdateMedicineDialog()); // Show update dialog
        deleteButton.addActionListener(e -> deleteMedicine());       // Delete medicine
        
        // Add buttons to panel
        panel.add(addButton);
        panel.add(updateButton);
        panel.add(deleteButton);
        
        return panel; // Return completed panel
    }
    
    // Method to create status panel for displaying information
    private JPanel createStatusPanel() {
        JPanel panel = new JPanel(new FlowLayout(FlowLayout.LEFT)); // Create panel with left alignment
        panel.setBorder(BorderFactory.createEtchedBorder());         // Add etched border
        
        totalValueLabel = new JLabel(); // Create label for status text
        panel.add(totalValueLabel);     // Add label to panel
        
        return panel; // Return completed panel
    }
    
    // Method to refresh table data from inventory manager
    private void refreshTable() {
        tableModel.setRowCount(0); // Clear existing rows
        ArrayList<Medicine> medicines = inventoryManager.getAllMedicines(); // Get all medicines
        
        // Loop through medicines and add to table
        for (Medicine medicine : medicines) {
            // Create row data array
            Object[] row = {
                medicine.getMedicineId(),                    // Medicine ID
                medicine.getName(),                          // Name
                medicine.getCategory(),                      // Category
                String.format("%.2f", medicine.getPrice()), // Price formatted to 2 decimal places
                medicine.getQuantity(),                      // Quantity
                medicine.getExpiryDate(),                    // Expiry Date
                medicine.getManufacturer()                   // Manufacturer
            };
            tableModel.addRow(row); // Add row to table model
        }
        
        updateStatusBar(); // Update status bar information
    }
    
    // Method to update status bar with current information
    private void updateStatusBar() {
        double totalValue = inventoryManager.getTotalInventoryValue(); // Get total value
        int totalMedicines = inventoryManager.getAllMedicines().size(); // Get medicine count
        // Format and set status text
        totalValueLabel.setText(String.format("Total Medicines: %d | Total Inventory Value: RM %.2f", 
                                             totalMedicines, totalValue));
    }
    
    // Method to perform search based on user input
    private void performSearch() {
        String searchText = searchField.getText().trim(); // Get search text and trim whitespace
        if (searchText.isEmpty()) { // Check if search text is empty
            JOptionPane.showMessageDialog(this, "Please enter search text", "Search Error", JOptionPane.WARNING_MESSAGE);
            return; // Exit method if no search text
        }
        
        String searchType = (String) searchTypeCombo.getSelectedItem(); // Get selected search type
        ArrayList<Medicine> results = new ArrayList<>(); // Create results list
        
        try {
            // Switch based on search type
            switch (searchType) {
                case "Name":
                    results = inventoryManager.searchMedicineByName(searchText); // Search by name
                    break;
                case "Category":
                    results = inventoryManager.searchMedicineByCategory(searchText); // Search by category
                    break;
                case "ID":
                    Medicine medicine = inventoryManager.findMedicineById(searchText); // Search by ID
                    if (medicine != null) {
                        results.add(medicine); // Add to results if found
                    }
                    break;
            }
            
            displaySearchResults(results); // Display search results
        } catch (Exception e) {
            // Show error message if search fails
            JOptionPane.showMessageDialog(this, "Search error: " + e.getMessage(), "Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Method to display search results in table
    private void displaySearchResults(ArrayList<Medicine> results) {
        tableModel.setRowCount(0); // Clear existing rows
        
        if (results.isEmpty()) { // Check if no results found
            JOptionPane.showMessageDialog(this, "No medicines found matching your search criteria", 
                                        "Search Results", JOptionPane.INFORMATION_MESSAGE);
            return; // Exit method
        }
        
        // Loop through results and add to table
        for (Medicine medicine : results) {
            // Create row data array
            Object[] row = {
                medicine.getMedicineId(),                    // Medicine ID
                medicine.getName(),                          // Name
                medicine.getCategory(),                      // Category
                String.format("%.2f", medicine.getPrice()), // Price formatted
                medicine.getQuantity(),                      // Quantity
                medicine.getExpiryDate(),                    // Expiry Date
                medicine.getManufacturer()                   // Manufacturer
            };
            tableModel.addRow(row); // Add row to table
        }
    }
    
    // Method to show dialog for adding new medicine
    private void showAddMedicineDialog() {
        MedicineDialog dialog = new MedicineDialog(this, "Add Medicine", null); // Create dialog
        dialog.setVisible(true); // Show dialog
        
        if (dialog.isConfirmed()) { // If user confirmed
            Medicine newMedicine = dialog.getMedicine(); // Get medicine data
            try {
                inventoryManager.addMedicine(newMedicine); // Add to inventory
                refreshTable(); // Refresh table display
                // Show success message
                JOptionPane.showMessageDialog(this, "Medicine added successfully!", 
                                            "Success", JOptionPane.INFORMATION_MESSAGE);
            } catch (IllegalArgumentException e) {
                // Show error message if add fails
                JOptionPane.showMessageDialog(this, "Error adding medicine: " + e.getMessage(), 
                                            "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    // Method to show dialog for updating existing medicine
    private void showUpdateMedicineDialog() {
        int selectedRow = medicineTable.getSelectedRow(); // Get selected row
        if (selectedRow == -1) { // Check if no row selected
            JOptionPane.showMessageDialog(this, "Please select a medicine to update", 
                                        "Selection Error", JOptionPane.WARNING_MESSAGE);
            return; // Exit method
        }
        
        String medicineId = (String) tableModel.getValueAt(selectedRow, 0); // Get medicine ID
        Medicine medicine = inventoryManager.findMedicineById(medicineId);   // Find medicine
        
        MedicineDialog dialog = new MedicineDialog(this, "Update Medicine", medicine); // Create dialog
        dialog.setVisible(true); // Show dialog
        
        if (dialog.isConfirmed()) { // If user confirmed
            Medicine updatedMedicine = dialog.getMedicine(); // Get updated data
            if (inventoryManager.updateMedicine(medicineId, updatedMedicine)) { // Update medicine
                refreshTable(); // Refresh table display
                // Show success message
                JOptionPane.showMessageDialog(this, "Medicine updated successfully!", 
                                            "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                // Show error message if update fails
                JOptionPane.showMessageDialog(this, "Error updating medicine", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    // Method to delete selected medicine
    private void deleteMedicine() {
        int selectedRow = medicineTable.getSelectedRow(); // Get selected row
        if (selectedRow == -1) { // Check if no row selected
            JOptionPane.showMessageDialog(this, "Please select a medicine to delete", 
                                        "Selection Error", JOptionPane.WARNING_MESSAGE);
            return; // Exit method
        }
        
        String medicineId = (String) tableModel.getValueAt(selectedRow, 0);   // Get medicine ID
        String medicineName = (String) tableModel.getValueAt(selectedRow, 1); // Get medicine name
        
        // Show confirmation dialog
        int result = JOptionPane.showConfirmDialog(this, 
                                                 "Are you sure you want to delete medicine: " + medicineName + "?",
                                                 "Confirm Delete", JOptionPane.YES_NO_OPTION);
        
        if (result == JOptionPane.YES_OPTION) { // If user confirmed deletion
            if (inventoryManager.deleteMedicine(medicineId)) { // Delete medicine
                refreshTable(); // Refresh table display
                // Show success message
                JOptionPane.showMessageDialog(this, "Medicine deleted successfully!", 
                                            "Success", JOptionPane.INFORMATION_MESSAGE);
            } else {
                // Show error message if deletion fails
                JOptionPane.showMessageDialog(this, "Error deleting medicine", 
                                            "Error", JOptionPane.ERROR_MESSAGE);
            }
        }
    }
    
    // Method to show low stock report
    private void showLowStockReport() {
        // Get threshold from user input
        String thresholdStr = JOptionPane.showInputDialog(this, "Enter low stock threshold:", "50");
        if (thresholdStr == null) return; // Exit if user cancelled
        
        try {
            int threshold = Integer.parseInt(thresholdStr); // Parse threshold
            ArrayList<Medicine> lowStockMedicines = inventoryManager.getLowStockMedicines(threshold); // Get low stock medicines
            
            if (lowStockMedicines.isEmpty()) { // Check if no low stock medicines
                JOptionPane.showMessageDialog(this, "No medicines found with low stock", 
                                            "Low Stock Report", JOptionPane.INFORMATION_MESSAGE);
                return; 
            }
            
            // Build report string
            StringBuilder report = new StringBuilder("Low Stock Medicines less than " + threshold + ":\n\n");
            for (Medicine medicine : lowStockMedicines) {
                report.append(String.format("%s  %s: only %d units\n", 
                                           medicine.getMedicineId(), medicine.getName(), medicine.getQuantity()));
            }
            
            // Create text area for report display
            JTextArea textArea = new JTextArea(report.toString());
            textArea.setEditable(false); // Make text area read-only
            JScrollPane scrollPane = new JScrollPane(textArea); // Add scrolling
            scrollPane.setPreferredSize(new Dimension(400, 300)); 
            
            // Show report in message dialog
            JOptionPane.showMessageDialog(this, scrollPane, "Low Stock Report", JOptionPane.INFORMATION_MESSAGE);
            
        } catch (NumberFormatException e) {
            // Show error for invalid number input
            JOptionPane.showMessageDialog(this, "Please enter a valid number", 
                                        "Input Error", JOptionPane.ERROR_MESSAGE);
        }
    }
    
    // Method to show inventory value report
    private void showInventoryValue() {
        double totalValue = inventoryManager.getTotalInventoryValue(); // Get total value
        int totalMedicines = inventoryManager.getAllMedicines().size(); // Get medicine count
        
        // Format report message
        String message = String.format("Inventory Summary:\n\n" +
                                     "Total Medicines: %d\n" +
                                     "Total Inventory Value: RM %.2f", 
                                     totalMedicines, totalValue);
        
        // Show inventory value report
        JOptionPane.showMessageDialog(this, message, "Inventory Value Report", JOptionPane.INFORMATION_MESSAGE);
    }
    
    // Method to show about dialog
    private void showAboutDialog() {
        // Create about message
        String message = "Pharmacy Inventory Management System\n\n" +
                        "This system helps manage pharmacy inventory\n" +
                        "including medicine tracking, stock management,\n" +
                        "and reporting features.";
        
        // Show about dialog
        JOptionPane.showMessageDialog(this, message, "About", JOptionPane.INFORMATION_MESSAGE);
    }
}
