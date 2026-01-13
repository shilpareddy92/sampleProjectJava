package InventoryManagementSystem;

public class Clothing extends Item{
    int size;

    public Clothing(int id, String name, double price, int quantity) {
        super(id, name, price, quantity);
    }
}
