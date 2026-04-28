package app.model;

public class Syrup extends Medicine {
    public Syrup(String name, int quantity, int threshold) {
        super(name, quantity, threshold);
    }
    
    @Override
    public String getCategory() {
        return "Syrup";
    }
    
}
