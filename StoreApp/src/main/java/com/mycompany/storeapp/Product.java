package com.mycompany.storeapp;

public class Product {
    private int id;
    private String name;
    private double price;
    private int quantity;
    private String customerName;

    public Product(int id, String name, double price, int quantity, String customerName) {
        this.id = id;
        this.name = name;
        this.price = price;
        this.quantity = quantity;
        this.customerName = customerName;
    }

    @Override
    public String toString() {
        return "ID: " + id + " | Товар: " + name + " | Клиент: " + customerName + " | Цена: " + price + " | Кол-во: " + quantity;
    }
}
