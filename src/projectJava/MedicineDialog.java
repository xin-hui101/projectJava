package projectJava;
import javax.swing.*;
import java.awt.*;
import java.awt.event.ActionEvent;
import java.awt.event.ActionListener;

public class MedicineDialog extends JDialog {
	  private static final long serialVersionUID = 1L; // Required for serialization about warning prevention
 private JTextField idField, nameField, categoryField, priceField, quantityField, expiryField, manufacturerField;
 private boolean confirmed = false;
 private Medicine medicine;
 
 public MedicineDialog(JFrame parent, String title, Medicine medicine) {
     super(parent, title, true);
     this.medicine = medicine;
     initializeDialog();
     if (medicine != null) {
         populateFields(); //If editing existing data, fill the form with current values
     }
 }
 
 private void initializeDialog() {
     setLayout(new BorderLayout());
     setSize(400, 300);
     setLocationRelativeTo(getParent()); //Center dialog relative to parent window
     
     // Create form panel
     JPanel formPanel = new JPanel(new GridBagLayout());
     GridBagConstraints gbc = new GridBagConstraints();
     gbc.insets = new Insets(5, 5, 5, 5);
     gbc.anchor = GridBagConstraints.WEST;  //Align components to the left
     
     // Medicine ID
     gbc.gridx = 0; gbc.gridy = 0;
     formPanel.add(new JLabel("Medicine ID:"), gbc);
     gbc.gridx = 1;
     idField = new JTextField(15);
     formPanel.add(idField, gbc);
     
     // Name
     gbc.gridx = 0; gbc.gridy = 1;
     formPanel.add(new JLabel("Name:"), gbc);
     gbc.gridx = 1;
     nameField = new JTextField(15);
     formPanel.add(nameField, gbc);
     
     // Category
     gbc.gridx = 0; gbc.gridy = 2;
     formPanel.add(new JLabel("Category:"), gbc);
     gbc.gridx = 1;
     categoryField = new JTextField(15);
     formPanel.add(categoryField, gbc);
     
     // Price
     gbc.gridx = 0; gbc.gridy = 3;
     formPanel.add(new JLabel("Price (RM):"), gbc);
     gbc.gridx = 1;
     priceField = new JTextField(15);
     formPanel.add(priceField, gbc);
     
     // Quantity
     gbc.gridx = 0; gbc.gridy = 4;
     formPanel.add(new JLabel("Quantity:"), gbc);
     gbc.gridx = 1;
     quantityField = new JTextField(15);
     formPanel.add(quantityField, gbc);
     
     // Expiry Date
     gbc.gridx = 0; gbc.gridy = 5;
     formPanel.add(new JLabel("Expiry Date:"), gbc);
     gbc.gridx = 1;
     expiryField = new JTextField(15);
     formPanel.add(expiryField, gbc);
     
     // Manufacturer
     gbc.gridx = 0; gbc.gridy = 6;
     formPanel.add(new JLabel("Manufacturer:"), gbc);
     gbc.gridx = 1;
     manufacturerField = new JTextField(15);
     formPanel.add(manufacturerField, gbc);
     
     add(formPanel, BorderLayout.CENTER);
     
     // Create button panel
     JPanel buttonPanel = new JPanel(new FlowLayout());
     JButton saveButton = new JButton("Save");
     JButton cancelButton = new JButton("Cancel");
     
     saveButton.addActionListener(new ActionListener() {
         @Override
         public void actionPerformed(ActionEvent e) {
             if (validateFields()) {
                 confirmed = true;
                 dispose();
             }
         }
     });
     
     cancelButton.addActionListener(e -> dispose());
     
     buttonPanel.add(saveButton);
     buttonPanel.add(cancelButton);
     add(buttonPanel, BorderLayout.SOUTH);
 }
 
 private void populateFields() {
     idField.setText(medicine.getMedicineId());
     idField.setEnabled(false); // Don't allow ID changes for updates
     nameField.setText(medicine.getName());
     categoryField.setText(medicine.getCategory());
     priceField.setText(String.valueOf(medicine.getPrice()));
     quantityField.setText(String.valueOf(medicine.getQuantity()));
     expiryField.setText(medicine.getExpiryDate());
     manufacturerField.setText(medicine.getManufacturer());
 }
 
 // Validates all fields, shows error messages if invalid
 private boolean validateFields() {
     try {
         String id = idField.getText().trim();
         String name = nameField.getText().trim();
         String category = categoryField.getText().trim();
         String priceText = priceField.getText().trim();
         String quantityText = quantityField.getText().trim();
         String expiry = expiryField.getText().trim();
         String manufacturer = manufacturerField.getText().trim();
         
         if (id.isEmpty() || name.isEmpty() || category.isEmpty() || 
             priceText.isEmpty() || quantityText.isEmpty() || 
             expiry.isEmpty() || manufacturer.isEmpty()) {
             throw new IllegalArgumentException("All fields are required");
         }
         
         double price = Double.parseDouble(priceText);
         int quantity = Integer.parseInt(quantityText);
         
         if (price < 0) {
             throw new IllegalArgumentException("Price cannot be negative");
         }
         
         if (quantity < 0) {
             throw new IllegalArgumentException("Quantity cannot be negative");
         }
         
         return true;
         
     } catch (NumberFormatException e) {
         JOptionPane.showMessageDialog(this, "Please enter valid numbers for price and quantity", 
                                     "Input Error", JOptionPane.ERROR_MESSAGE);
         return false;
     } catch (IllegalArgumentException e) {
         JOptionPane.showMessageDialog(this, e.getMessage(), "Validation Error", JOptionPane.ERROR_MESSAGE);
         return false;
     }
 }
 
 // click save =confirm
 public boolean isConfirmed() {
     return confirmed;
 }
 
 
 //Returns a new Medicine object using the input data if already confirm=save
 public Medicine getMedicine() {
     if (!confirmed) return null;
     
     try {
         return new Medicine(
             idField.getText().trim(),
             nameField.getText().trim(),
             categoryField.getText().trim(),
             Double.parseDouble(priceField.getText().trim()),
             Integer.parseInt(quantityField.getText().trim()),
             expiryField.getText().trim(),
             manufacturerField.getText().trim()
         );
     } catch (Exception e) { //fail then null
         return null;
     }
 }
}
