package com.example.tiffinserviceapp;

import android.content.ContentValues;
import android.content.Context;
import android.database.Cursor;
import android.database.sqlite.SQLiteDatabase;
import android.database.sqlite.SQLiteOpenHelper;

public class DatabaseHelper extends SQLiteOpenHelper {

    // Database Information
    private static final String DATABASE_NAME = "TiffinService.db";
    private static final int DATABASE_VERSION = 3; // Updated version to include order management

    // Table: Users
    private static final String TABLE_USERS = "users";
    private static final String COLUMN_USER_ID = "id";
    private static final String COLUMN_USERNAME = "username";
    private static final String COLUMN_PASSWORD = "password";
    private static final String COLUMN_ROLE = "role";

    // Table: Menu Items
    private static final String TABLE_MENU_ITEMS = "menu_items";
    private static final String COLUMN_MENU_ID = "id";
    private static final String COLUMN_VENDOR_ID = "vendor_id";
    private static final String COLUMN_NAME = "name";
    private static final String COLUMN_IMAGE_PATH = "image_path";
    private static final String COLUMN_DESCRIPTION = "description";
    private static final String COLUMN_PRICE = "price";
    private static final String COLUMN_AVAILABILITY = "availability";

    // Table: Orders
    private static final String TABLE_ORDERS = "orders";
    private static final String COLUMN_ORDER_ID = "order_id";
    private static final String COLUMN_ORDER_DETAILS = "order_details";
    private static final String COLUMN_ORDER_STATUS = "order_status"; // Pending, Processing, Completed

    // SQL Queries to create tables
    private static final String CREATE_USERS_TABLE = "CREATE TABLE " + TABLE_USERS + "("
            + COLUMN_USER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT,"
            + COLUMN_USERNAME + " TEXT UNIQUE,"
            + COLUMN_PASSWORD + " TEXT,"
            + COLUMN_ROLE + " TEXT)";

    private static final String CREATE_MENU_ITEMS_TABLE = "CREATE TABLE " + TABLE_MENU_ITEMS + "("
            + COLUMN_MENU_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_VENDOR_ID + " INTEGER, "
            + COLUMN_NAME + " TEXT, "
            + COLUMN_IMAGE_PATH + " TEXT, "
            + COLUMN_DESCRIPTION + " TEXT, "
            + COLUMN_PRICE + " REAL, "
            + COLUMN_AVAILABILITY + " INTEGER)";

    private static final String CREATE_ORDERS_TABLE = "CREATE TABLE " + TABLE_ORDERS + "("
            + COLUMN_ORDER_ID + " INTEGER PRIMARY KEY AUTOINCREMENT, "
            + COLUMN_ORDER_DETAILS + " TEXT, "
            + COLUMN_ORDER_STATUS + " TEXT)";

    // Constructor
    public DatabaseHelper(Context context) {
        super(context, DATABASE_NAME, null, DATABASE_VERSION);
    }

    @Override
    public void onCreate(SQLiteDatabase db) {
        db.execSQL(CREATE_USERS_TABLE);
        db.execSQL(CREATE_MENU_ITEMS_TABLE);
        db.execSQL(CREATE_ORDERS_TABLE);  // Add Orders Table creation
    }

    @Override
    public void onUpgrade(SQLiteDatabase db, int oldVersion, int newVersion) {
        if (oldVersion < 3) {
            db.execSQL(CREATE_ORDERS_TABLE); // Upgrade the database to include Orders table
        }
    }

    // --- User Management Methods ---

    // Add a new user
    public long addUser(String username, String password) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USERNAME, username);
        values.put(COLUMN_PASSWORD, password);
        long id = db.insert(TABLE_USERS, null, values);
        db.close();
        return id;
    }

    // Check if user exists
    public boolean checkUser(String username, String password) {
        SQLiteDatabase db = this.getReadableDatabase();
        String selection = COLUMN_USERNAME + " = ? AND " + COLUMN_PASSWORD + " = ?";
        String[] selectionArgs = {username, password};
        Cursor cursor = db.query(TABLE_USERS, null, selection, selectionArgs, null, null, null);
        boolean exists = (cursor.getCount() > 0);
        cursor.close();
        db.close();
        return exists;
    }

    // Update user profile (username and password)
    public int updateUserProfile(int userId, String newUsername, String newPassword) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_USERNAME, newUsername);
        values.put(COLUMN_PASSWORD, newPassword);
        int rowsAffected = db.update(TABLE_USERS, values, COLUMN_USER_ID + " = ?", new String[]{String.valueOf(userId)});
        db.close();
        return rowsAffected;
    }

    // Get user details by ID
    public Cursor getUserById(int userId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_USERS, null, COLUMN_USER_ID + "=?", new String[]{String.valueOf(userId)}, null, null, null);
    }

    // Update user role
    public void updateUserRole(String username, String role) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ROLE, role);
        db.update(TABLE_USERS, values, COLUMN_USERNAME + " = ?", new String[]{username});
        db.close();
    }

    // Get user role
    public String getUserRole(String username) {
        SQLiteDatabase db = this.getReadableDatabase();
        String[] columns = {COLUMN_ROLE};
        String selection = COLUMN_USERNAME + " = ?";
        String[] selectionArgs = {username};
        Cursor cursor = db.query(TABLE_USERS, columns, selection, selectionArgs, null, null, null);
        String role = null;
        if (cursor.moveToFirst()) {
            role = cursor.getString(cursor.getColumnIndex(COLUMN_ROLE));
        }
        cursor.close();
        db.close();
        return role;
    }

    // --- Menu Management Methods ---

    // Add a new menu item
    public long addMenuItem(MenuItem item) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_VENDOR_ID, item.getVendorId());
        values.put(COLUMN_NAME, item.getName());
        values.put(COLUMN_IMAGE_PATH, item.getImagePath());
        values.put(COLUMN_DESCRIPTION, item.getDescription());
        values.put(COLUMN_PRICE, item.getPrice());
        values.put(COLUMN_AVAILABILITY, item.isAvailable() ? 1 : 0);

        long id = db.insert(TABLE_MENU_ITEMS, null, values);
        db.close();
        return id;
    }

    // Get all menu items for a vendor
    public Cursor getMenuItems(long vendorId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_MENU_ITEMS, null, COLUMN_VENDOR_ID + "=?", new String[]{String.valueOf(vendorId)}, null, null, COLUMN_NAME);
    }

    // Update menu item availability
    public int updateMenuItemAvailability(long itemId, boolean availability) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_AVAILABILITY, availability ? 1 : 0);
        int rowsAffected = db.update(TABLE_MENU_ITEMS, values, COLUMN_MENU_ID + " = ?", new String[]{String.valueOf(itemId)});
        db.close();
        return rowsAffected;
    }

    // Delete a menu item
    public void deleteMenuItem(long itemId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_MENU_ITEMS, COLUMN_MENU_ID + " = ?", new String[]{String.valueOf(itemId)});
        db.close();
    }

    // Retrieve a specific menu item by ID
    public Cursor getMenuItemById(long itemId) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_MENU_ITEMS, null, COLUMN_MENU_ID + "=?", new String[]{String.valueOf(itemId)}, null, null, null);
    }

    // --- Order Management Methods ---

    // Add a new order
    public long addOrder(String orderDetails, String status) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ORDER_DETAILS, orderDetails);
        values.put(COLUMN_ORDER_STATUS, status);
        long id = db.insert(TABLE_ORDERS, null, values);
        db.close();
        return id;
    }

    // Update the order status
    public int updateOrderStatus(int orderId, String newStatus) {
        SQLiteDatabase db = this.getWritableDatabase();
        ContentValues values = new ContentValues();
        values.put(COLUMN_ORDER_STATUS, newStatus);
        int rowsAffected = db.update(TABLE_ORDERS, values, COLUMN_ORDER_ID + " = ?", new String[]{String.valueOf(orderId)});
        db.close();
        return rowsAffected;
    }

    // Retrieve all orders by status (e.g., Pending, Processing, Completed)
    public Cursor getOrdersByStatus(String status) {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_ORDERS, null, COLUMN_ORDER_STATUS + "=?", new String[]{status}, null, null, COLUMN_ORDER_ID + " ASC");
    }

    // Retrieve all orders
    public Cursor getAllOrders() {
        SQLiteDatabase db = this.getReadableDatabase();
        return db.query(TABLE_ORDERS, null, null, null, null, null, COLUMN_ORDER_ID + " ASC");
    }

    // Delete an order
    public void deleteOrder(int orderId) {
        SQLiteDatabase db = this.getWritableDatabase();
        db.delete(TABLE_ORDERS, COLUMN_ORDER_ID + " = ?", new String[]{String.valueOf(orderId)});
        db.close();
    }
}
