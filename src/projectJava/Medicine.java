package projectJava;

public class Medicine {
    // Private instance variables 
    private String medicineId;    // Unique identifier for medicine
    private String name;          // Name of the medicine
    private String category;      // Category/type of medicine
    private double price;         // Price per unit
    private int quantity;         // Available quantity in stock
    private String expiryDate;    // Expiration date
    private String manufacturer;  // Manufacturing company
    
    // Constructor to initialize Medicine object with all parameters
    public Medicine(String medicineId, String name, String category, 
                   double price, int quantity, String expiryDate, String manufacturer) {
        this.medicineId = medicineId;        // Set medicine ID
        this.name = name;                    // Set medicine name
        this.category = category;            // Set medicine category
        this.price = price;                  // Set medicine price
        this.quantity = quantity;            // Set medicine quantity
        this.expiryDate = expiryDate;        // Set expiry date
        this.manufacturer = manufacturer;    // Set manufacturer
    }
    
    // Getter methods to access private variables 
    public String getMedicineId() { return medicineId; }      // Return medicine ID
    public String getName() { return name; }                  // Return medicine name
    public String getCategory() { return category; }          // Return medicine category
    public double getPrice() { return price; }                // Return medicine price
    public int getQuantity() { return quantity; }             // Return medicine quantity
    public String getExpiryDate() { return expiryDate; }      // Return expiry date
    public String getManufacturer() { return manufacturer; }  // Return manufacturer
    
    // Setter methods to modify private variables 
    public void setMedicineId(String medicineId) { this.medicineId = medicineId; }        // Set medicine ID
    public void setName(String name) { this.name = name; }                                // Set medicine name
    public void setCategory(String category) { this.category = category; }               // Set medicine category
    public void setPrice(double price) { this.price = price; }                           // Set medicine price
    public void setQuantity(int quantity) { this.quantity = quantity; }                  // Set medicine quantity
    public void setExpiryDate(String expiryDate) { this.expiryDate = expiryDate; }       // Set expiry date
    public void setManufacturer(String manufacturer) { this.manufacturer = manufacturer; } // Set manufacturer
    
    // Override toString method to provide readable string representation
    @Override
    public String toString() {
        // Format medicine details into a readable string
        return String.format("ID: %s | Name: %s | Category: %s | Price: %.2f | Qty: %d | Expiry: %s | Manufacturer: %s",
                medicineId, name, category, price, quantity, expiryDate, manufacturer);
    }
}
