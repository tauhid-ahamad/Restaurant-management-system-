package model;

public class FoodItem extends MenuItem {

    public FoodItem(String id, String name,
                    double price, String category,
                    boolean available) {

        super(id, name, price, category, available);
    }

    @Override
    public void displayDetails() {

        System.out.println("Food ID: " + getId());
        System.out.println("Food Name: " + getName());
        System.out.println("Price: " + getPrice());
        System.out.println("Category: " + getCategory());
        System.out.println("Available: " + isAvailable());

    }
}