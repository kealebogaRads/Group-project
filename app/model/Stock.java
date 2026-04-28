package app.model;

public class Stock {
    private int quantity;
    private int minThreshold;

    public Stock(int quantity, int minThreshold) {
        this.quantity = quantity;
        this.minThreshold = minThreshold;
    }

    public void addStock(int amount) {
        if (amount <= 0) throw new IllegalArgumentException("Invalid amount");
        quantity += amount;
    }

    public void removeStock(int amount) {
        if (amount <= 0 || amount > quantity)
            throw new IllegalArgumentException("Invalid removal amount");
        quantity -= amount;
    }

    public boolean isLow() {
        return quantity < minThreshold;
    }

    public int getQuantity() {
        return quantity;
    }
}
