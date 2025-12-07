package projectJava;
import java.util.*; // Import utility classes for collections

public class InventoryManager {
    // Private ArrayList to store all medicines 
    private ArrayList<Medicine> medicines;
    
    // Constructor to initialize the inventory manager
    public InventoryManager() {
        medicines = new ArrayList<>(); // Initialize empty ArrayList
        initializeSampleData();        // Load sample data for demonstration
    }
    
    // Private method to add sample medicines for testing
    private void initializeSampleData() {
        // Add sample medicine 1 - Paracetamol
        addMedicine(new Medicine("MED001", "Paracetamol", "Painkiller", 5.50, 100, "2025-12-31", "ABC Pharma"));
        // Add sample medicine 2 - Amoxicillin
        addMedicine(new Medicine("MED002", "Amoxicillin", "Antibiotic", 12.80, 50, "2025-08-15", "XYZ Medical"));
        // Add sample medicine 3 - Vitamin C
        addMedicine(new Medicine("MED003", "Vitamin C", "Supplement", 8.90, 200, "2026-03-20", "Health Plus"));
        // Add sample medicine 4 - Aspirin
        addMedicine(new Medicine("MED004", "Aspirin", "Painkiller", 7.25, 75, "2025-10-10", "MediCorp"));
        // Add sample medicine 5 - Insulin
        addMedicine(new Medicine("MED005", "Insulin", "Diabetes", 45.00, 25, "2025-07-30", "DiabetesCare"));
    }
    
    // Method to add a new medicine to the inventory
    public void addMedicine(Medicine medicine) throws IllegalArgumentException {
        // Check if medicine object is null
        if (medicine == null) {
            throw new IllegalArgumentException("Medicine cannot be null");
        }
        // Check if medicine ID already exists
        if (findMedicineById(medicine.getMedicineId()) != null) {
            throw new IllegalArgumentException("Medicine ID already exists");
        }
        // Add medicine to the ArrayList
        medicines.add(medicine);
    }
    
    // Method to find a medicine by its ID
    public Medicine findMedicineById(String id) {
        // Loop through all medicines in the ArrayList
        for (Medicine medicine : medicines) {
            // Compare medicine ID with the search ID
            if (medicine.getMedicineId().equals(id)) {
                return medicine; // Return medicine if found
            }
        }
        return null; // Return null if not found
    }
    
    // Method to search medicines by name 
    public ArrayList<Medicine> searchMedicineByName(String name) {
        ArrayList<Medicine> results = new ArrayList<>(); // Create result list
        // Loop through all medicines
        for (Medicine medicine : medicines) {
            // Check if medicine name contains the search string (case-insensitive)
            if (medicine.getName().toLowerCase().contains(name.toLowerCase())) {
                results.add(medicine); // Add matching medicine to results
            }
        }
        return results; // Return list of matching medicines
    }
    
    // Method to search medicines by category 
    public ArrayList<Medicine> searchMedicineByCategory(String category) {
        ArrayList<Medicine> results = new ArrayList<>(); // Create result list
        // Loop through all medicines
        for (Medicine medicine : medicines) {
            // Check if medicine category contains the search string (case-insensitive)
            if (medicine.getCategory().toLowerCase().contains(category.toLowerCase())) {
                results.add(medicine); // Add matching medicine to results
            }
        }
        return results; // Return list of matching medicines
    }
    
    // Method to update an existing medicine
    public boolean updateMedicine(String id, Medicine updatedMedicine) {
        Medicine medicine = findMedicineById(id); // Find medicine by ID
        if (medicine != null) { // If medicine exists
            // Update all medicine properties
            medicine.setName(updatedMedicine.getName());
            medicine.setCategory(updatedMedicine.getCategory());
            medicine.setPrice(updatedMedicine.getPrice());
            medicine.setQuantity(updatedMedicine.getQuantity());
            medicine.setExpiryDate(updatedMedicine.getExpiryDate());
            medicine.setManufacturer(updatedMedicine.getManufacturer());
            return true; // Return true if update successful
        }
        return false; // Return false if medicine not found
    }
    
    // Method to delete a medicine by ID
    public boolean deleteMedicine(String id) {
        Medicine medicine = findMedicineById(id); // Find medicine by ID
        if (medicine != null) { // If medicine exists
            medicines.remove(medicine); // Remove medicine from ArrayList
            return true; // Return true if deletion successful
        }
        return false; // Return false if medicine not found
    }
    
    // Method to get all medicines in the inventory
    public ArrayList<Medicine> getAllMedicines() {
        return new ArrayList<>(medicines); // Return copy of medicines list
    }
    
    // Method to get medicines with low stock (below threshold)
    public ArrayList<Medicine> getLowStockMedicines(int threshold) {
        ArrayList<Medicine> lowStock = new ArrayList<>(); // Create result list
        // Loop through all medicines
        for (Medicine medicine : medicines) {
            // Check if quantity is below or equal to threshold
            if (medicine.getQuantity() <= threshold) {
                lowStock.add(medicine); // Add to low stock list
            }
        }
        return lowStock; // Return list of low stock medicines
    }
    
    // Method to calculate total inventory value
    public double getTotalInventoryValue() {
        double total = 0.0; // Initialize total value
        // Loop through all medicines
        for (Medicine medicine : medicines) {
            // Add (price * quantity) to total
            total += medicine.getPrice() * medicine.getQuantity();
        }
        return total; // Return total inventory value
    }
}