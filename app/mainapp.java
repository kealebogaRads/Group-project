package app;

import app.model.service.MedicineService;
import app.model.Medicine;
import app.model.Syrup;
import app.model.Tablets;
import app.model.service.util.InputHelper;

public class mainapp {
    public static void main(String[] args) {
        MedicineService service = new MedicineService();

        while (true){
            System.out.println("\n=== Medicine Restock Tracker ===");
            System.out.println("1. View Medicines");
            System.out.println("2. Add Medicine");
            System.out.println("3. Search Medicine");
            System.out.println("4. Restock Medicine");
            System.out.println("5. Low Stock Report");
            System.out.println("6. Exit");

            int choice = InputHelper.getIntInput("Choose: ");

            switch (choice) {
                case 1:
                    service.viewAll();
                    break;

                case 2:
                    String name = InputHelper.getStringInput("Name: ");
                    int qty = InputHelper.getIntInput("Quantity: ");
                    int threshold = InputHelper.getIntInput("Threshold: ");
                    int type = InputHelper.getIntInput("1.Tablets 2.Syrup: ");

                    if (type == 1)
                        service.addMedicine(new Tablets(name, qty, threshold));
                    else
                        service.addMedicine(new Syrup(name, qty, threshold));

                    break;

                case 3:
                    name = InputHelper.getStringInput("Enter name: ");
                    Medicine m = service.search(name);
                    System.out.println(m != null ? m : "Not found");
                    break;

                case 4:
                    name = InputHelper.getStringInput("Enter name: ");
                    int amount = InputHelper.getIntInput("Amount: ");
                    service.restock(name, amount);
                    break;

                case 5:
                    service.lowStockReport();
                    break;

                case 6:
                    System.out.println("Goodbye!");
                    return;

                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
        
}