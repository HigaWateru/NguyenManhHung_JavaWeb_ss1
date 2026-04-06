package org.example;

public interface InventoryRepo {
    int getStock(String foodName);
    void decreaseStock(String foodName, int quantity);
}
