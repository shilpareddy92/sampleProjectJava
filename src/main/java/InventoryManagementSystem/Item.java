package InventoryManagementSystem;

public class Item implements Comparable<Item> {
    private int id;
    private String name;
    private double price;
    private int quantity;

    //ascending order of price
    //<0 current object is smaller than the other object this -> other
    //=0 both items are equal
    //>0 current object is greater than  the other object other =>this
   /* @Override
    public int compareTo(Item other) {
       if(this.price <other.price) return -1;
       else if (this.price >other.price) return 1;
       else return 0;
    }*/

    public int compareTo(Item other) {
        if(this.name.compareTo(other.name) < 0) return -1;
        else if(this.name.compareTo(other.name) > 0) return 1;
        else return 0;
    }
    public Item(int id, String name, double price, int quantity) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
    }

    public int getId() {
        return id;
    }

    public String getName() {
        return name;
    }

    public double getPrice() {
        return price;
    }

    public int getQuantity() {
        return quantity;
    }

    public void setId(int id) {
        this.id = id;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setPrice(double price) {
        this.price = price;
    }

    public void setQuantity(int quantity) {
        this.quantity = quantity;
    }


}
