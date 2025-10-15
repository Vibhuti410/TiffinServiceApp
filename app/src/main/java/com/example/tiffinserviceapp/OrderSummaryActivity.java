package com.example.tiffinserviceapp;

import android.database.Cursor;
import android.os.Bundle;
import android.widget.ListView;
import android.widget.SimpleCursorAdapter;
import androidx.appcompat.app.AppCompatActivity;

public class OrderSummaryActivity extends AppCompatActivity {

    private ListView listViewOrders;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary);

        listViewOrders = findViewById(R.id.listViewOrders);
        dbHelper = new DatabaseHelper(this);

        // Fetch all orders from the database
        Cursor cursor = dbHelper.getAllOrders();

        // Define columns we want to bind from the database (order details and status)
        String[] fromColumns = {"order_details", "order_status"};

        // Define corresponding view IDs to bind the data to in the layout
        int[] toViews = {R.id.textOrderDetails, R.id.textOrderStatus};

        // Create an adapter to map columns of the database to the views in the layout
        SimpleCursorAdapter adapter = new SimpleCursorAdapter(
                this,
                R.layout.item_order, // The layout you've provided
                cursor,
                fromColumns,
                toViews,
                0
        );

        // Set the adapter to the ListView
        listViewOrders.setAdapter(adapter);
    }
}
