package com.example.tiffinserviceapp;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.TextView;
import androidx.appcompat.app.AppCompatActivity;

public class RevenueTrackingActivity extends AppCompatActivity {

    private TextView totalRevenue;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_revenue_tracking);

        totalRevenue = findViewById(R.id.textTotalRevenue);
        dbHelper = new DatabaseHelper(this);

        // Calculate total revenue (simplified example)
        double revenue = 0.0;
        Cursor cursor = dbHelper.getAllOrders();
        while (cursor.moveToNext()) {
            // Assuming order_details contains price details for simplicity
            String details = cursor.getString(cursor.getColumnIndex("order_details"));
            // Extract price from order_details string (simplified)
            revenue += Double.parseDouble(details.split(" ")[1]); // Example: "Item 50.00"
        }
        cursor.close();

        totalRevenue.setText("Total Revenue: $" + revenue);
    }
}
