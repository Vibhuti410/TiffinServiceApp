package com.example.tiffinserviceapp;

import android.os.Parcel;
import android.os.Parcelable;
import java.util.ArrayList;
import java.util.List;

public class MenuItem implements Parcelable {
    private long id;
    private long vendorId;
    private String name;
    private String imagePath;
    private String description;
    private double price;
    private boolean available;
    private int quantity; // Added quantity field

    // Constructor
    public MenuItem(long vendorId, String name, String imagePath,
                    String description, double price, boolean available) {
        this.vendorId = vendorId;
        this.name = name;
        this.imagePath = imagePath;
        this.description = description;
        this.price = price;
        this.available = available;
        this.quantity = 1; // Default quantity set to 1
    }

    // Constructor with quantity
    public MenuItem(long vendorId, String name, String imagePath,
                    String description, double price, boolean available, int quantity) {
        this.vendorId = vendorId;
        this.name = name;
        this.imagePath = imagePath;
        this.description = description;
        this.price = price;
        this.available = available;
        this.quantity = quantity;
    }

    // Parcelable constructor
    protected MenuItem(Parcel in) {
        id = in.readLong();
        vendorId = in.readLong();
        name = in.readString();
        imagePath = in.readString();
        description = in.readString();
        price = in.readDouble();
        available = in.readByte() != 0;
        quantity = in.readInt(); // Reading quantity from Parcel
    }

    // Getters and setters
    public long getId() { return id; }
    public void setId(long id) { this.id = id; }

    public long getVendorId() { return vendorId; }
    public void setVendorId(long vendorId) { this.vendorId = vendorId; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getImagePath() { return imagePath; }
    public void setImagePath(String imagePath) { this.imagePath = imagePath; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public double getPrice() { return price; }
    public void setPrice(double price) { this.price = price; }

    public boolean isAvailable() { return available; }
    public void setAvailable(boolean available) { this.available = available; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    // Parcelable implementation
    @Override
    public int describeContents() {
        return 0;
    }

    @Override
    public void writeToParcel(Parcel dest, int flags) {
        dest.writeLong(id);
        dest.writeLong(vendorId);
        dest.writeString(name);
        dest.writeString(imagePath);
        dest.writeString(description);
        dest.writeDouble(price);
        dest.writeByte((byte) (available ? 1 : 0));
        dest.writeInt(quantity); // Writing quantity to Parcel
    }

    public static final Creator<MenuItem> CREATOR = new Creator<MenuItem>() {
        @Override
        public MenuItem createFromParcel(Parcel in) {
            return new MenuItem(in);
        }

        @Override
        public MenuItem[] newArray(int size) {
            return new MenuItem[size];
        }
    };

    // Static method to create sample menu items
    public static List<MenuItem> createSampleMenu() {
        List<MenuItem> menuItems = new ArrayList<>();

        // Add sample menu items with default quantity
        menuItems.add(new MenuItem(
                1,  // vendorId
                "Butter Chicken",
                "butter_chicken_image",
                "Creamy, rich butter chicken curry with tender pieces of chicken",
                12.99,
                true,
                1 // Default quantity
        ));

        menuItems.add(new MenuItem(
                1,  // vendorId
                "Dal Makhani",
                "dal_makhani_image",
                "Creamy black lentils cooked overnight with butter and spices",
                9.99,
                true,
                1 // Default quantity
        ));

        menuItems.add(new MenuItem(
                1,  // vendorId
                "Paneer Tikka",
                "paneer_tikka_image",
                "Grilled cottage cheese marinated in spices",
                10.99,
                true,
                1 // Default quantity
        ));

        menuItems.add(new MenuItem(
                1,  // vendorId
                "Naan Bread",
                "naan_image",
                "Freshly baked Indian bread",
                2.99,
                true,
                1 // Default quantity
        ));

        menuItems.add(new MenuItem(
                1,  // vendorId
                "Biryani",
                "biryani_image",
                "Fragrant rice dish with aromatic spices",
                14.99,
                true,
                1 // Default quantity
        ));

        return menuItems;
    }
}
