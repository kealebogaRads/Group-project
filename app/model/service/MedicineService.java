package app.model.service;

import app.model.*;
import java.util.ArrayList;

public class MedicineService {
    private ArrayList<Medicine> medicines = new ArrayList<>();

    public MedicineService() {
        medicines.add(new Syrup("Cough Syrup", 50, 10));
        medicines.add(new Tablets("Pain Reliever", 100, 20));
    }
    public void addMedicine(Medicine medicine) {
        medicines.add(medicine);
    }
    public void viewAll(){
         for (Medicine m : medicines) {
            System.out.println(m);
        }
    }
     public Medicine search(String name) {
        for (Medicine m : medicines) {
            if (m.getName().equalsIgnoreCase(name)) {
                return m;
            }
        }
        return null;
    }

    public void restock(String name, int amount) {
        Medicine m = search(name);
        if (m != null) {
            m.restock(amount); // POLYMORPHISM
        } else {
            System.out.println("Medicine not found.");
        }
    }

    public void lowStockReport() {
        System.out.println("Low Stock Medicines:");
        for (Medicine m : medicines) {
            if (m.getStock().isLow()) {
                System.out.println(m);
            }
        }
    }
}
