package InventoryManagementSystem;

public class Electronics extends Item{

    private int year;

    public Electronics(int id, String name, double price, int quantity) {
        super(id, name, price, quantity);
    }
}
