package app.model;

import app.model.service.util.exceptions.contracts.Restockable;

public abstract class Medicine implements Restockable {
    private String name;
    private Stock stock;

    public Medicine(String name, int quantity, int threshold) {
        this.name = name;
        this.stock = new Stock(quantity, threshold);
    }

    public String getName() {
        return name;
    }
     public Stock getStock() {
        return stock;
    }

    public abstract String getCategory();

    @Override
    public void restock(int amount) {
        stock.addStock(amount);
    }

    @Override
    public String toString() {
        return name + " | Qty: " + stock.getQuantity() + " | Category: " + getCategory();
    }

}
