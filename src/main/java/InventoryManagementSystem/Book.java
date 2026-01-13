package InventoryManagementSystem;

public class Book  extends Item{

    private String author;

    public Book(int id, String name, double price, int quantity) {
        super(id, name, price, quantity);
    }
}
