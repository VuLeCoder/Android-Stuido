package com.example.onthi_25_05;

import java.io.Serializable;

public class Book implements Serializable {
    private final String ID;
    private String Name;
    private String Author;
    private float Price;
    private int Quantity;
    private final int Type;
    private float ThanhTien;

    public Book(String id, String name, String author, float price, int quantity, int type) {
        ID = id;
        Name = name;
        Author = author;
        Price = price;
        Quantity = quantity;
        Type = type;
        ThanhTien = tinhThanhTien();
    }

    public String getID() { return ID; }
    public String getName() { return Name; }
    public String getAuthor() { return Author; }
    public float getPrice() { return Price; }
    public int getQuantity() { return Quantity; }
    public int getType() { return Type; }
    public float getThanhTien() { return ThanhTien; }

    public void setName(String name) { Name = name; }
    public void setAuthor(String author) { Author = author; }
    public void setPrice(float price) {
        Price = price;
        ThanhTien = tinhThanhTien();
    }
    public void setQuantity(int quantity) {
        Quantity = quantity;
        ThanhTien = tinhThanhTien();
    }

    public float tinhThanhTien() {
        switch(Type) {
            case 0: { return Price * Quantity; }
            case 1: { return Price * Quantity * 0.95f; }
            case 2: { return Price * Quantity * 0.9f; }
        }
        return Price * Quantity;
    }
}
