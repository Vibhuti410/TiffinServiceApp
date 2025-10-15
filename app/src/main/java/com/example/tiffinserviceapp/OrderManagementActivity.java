// OrderManagementActivity.java
package com.example.tiffinserviceapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.ListView;
import android.widget.ArrayAdapter;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import java.util.ArrayList;
import android.widget.AdapterView;
import androidx.cardview.widget.CardView;
import android.content.Intent;

public class OrderManagementActivity extends AppCompatActivity {

    private ListView orderListView;
    private Button btnPendingOrders;
    private Button btnCompletedOrders;
    private Button btnProcessOrder;
    private ArrayList<String> ordersList;
    private ArrayAdapter<String> ordersAdapter;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_management);

        // Initialize views
        initializeViews();

        // Setup dummy data - Replace this with your actual data source
        setupDummyData();

        // Setup click listeners
        setupClickListeners();
    }

    private void initializeViews() {
        orderListView = findViewById(R.id.orderListView);
        btnPendingOrders = findViewById(R.id.btnPendingOrders);
        btnCompletedOrders = findViewById(R.id.btnCompletedOrders);
        btnProcessOrder = findViewById(R.id.btnProcessOrder);

        ordersList = new ArrayList<>();
        ordersAdapter = new ArrayAdapter<>(this,
                android.R.layout.simple_list_item_1, ordersList);
        orderListView.setAdapter(ordersAdapter);
    }

    private void setupDummyData() {
        // Add sample orders - Replace with your actual data
        ordersList.add("Order #1001 - 2 Veg Thali, Status: Pending");
        ordersList.add("Order #1002 - 1 Special Thali, Status: Pending");
        ordersList.add("Order #1003 - 3 Roti + Dal, Status: Completed");
        ordersAdapter.notifyDataSetChanged();
    }

    private void setupClickListeners() {
        // Pending Orders Button
        btnPendingOrders.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showPendingOrders();
            }
        });

        // Completed Orders Button
        btnCompletedOrders.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                showCompletedOrders();
            }
        });

        // Process Order Button
        btnProcessOrder.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                processSelectedOrder();
            }
        });

        // ListView Item Click
        orderListView.setOnItemClickListener(new AdapterView.OnItemClickListener() {
            @Override
            public void onItemClick(AdapterView<?> parent, View view, int position, long id) {
                String selectedOrder = ordersList.get(position);
                showOrderDetails(selectedOrder);
            }
        });
    }

    private void showPendingOrders() {
        ordersList.clear();
        // Add your pending orders logic here
        ordersList.add("Order #1001 - 2 Veg Thali, Status: Pending");
        ordersList.add("Order #1002 - 1 Special Thali, Status: Pending");
        ordersAdapter.notifyDataSetChanged();
        Toast.makeText(this, "Showing Pending Orders", Toast.LENGTH_SHORT).show();
    }

    private void showCompletedOrders() {
        ordersList.clear();
        // Add your completed orders logic here
        ordersList.add("Order #1003 - 3 Roti + Dal, Status: Completed");
        ordersAdapter.notifyDataSetChanged();
        Toast.makeText(this, "Showing Completed Orders", Toast.LENGTH_SHORT).show();
    }

    private void processSelectedOrder() {
        // Get selected order from ListView and process it
        if(orderListView.getCheckedItemPosition() != ListView.INVALID_POSITION) {
            String selectedOrder = ordersList.get(orderListView.getCheckedItemPosition());
            Intent intent = new Intent(OrderManagementActivity.this, OrderProcessingActivity.class);
            intent.putExtra("orderDetails", selectedOrder);
            startActivity(intent);
        } else {
            Toast.makeText(this, "Please select an order to process", Toast.LENGTH_SHORT).show();
        }
    }

    private void showOrderDetails(String order) {
        Intent intent = new Intent(OrderManagementActivity.this, OrderDetailsActivity.class);
        intent.putExtra("orderDetails", order);
        startActivity(intent);
    }
}