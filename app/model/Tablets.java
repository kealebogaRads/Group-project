package app.model;

public class Tablets extends Medicine {
    public Tablets(String name, int quantity, int threshold) {
        super(name, quantity, threshold);
    }
     @Override
    public String getCategory() {
        return "Tablets";
    }
}
