// OrderDetailsActivity.java
package com.example.tiffinserviceapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import android.widget.ImageView;
import androidx.appcompat.app.AppCompatActivity;
import android.content.Intent;

public class OrderDetailsActivity extends AppCompatActivity {

    private TextView tvOrderId;
    private TextView tvCustomerName;
    private TextView tvOrderItems;
    private TextView tvOrderTotal;
    private TextView tvDeliveryAddress;
    private TextView tvOrderStatus;
    private TextView tvPaymentStatus;
    private Button btnBack;
    private Button btnUpdateStatus;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_details);

        initializeViews();
        setupOrderDetails();
        setupClickListeners();
    }

    private void initializeViews() {
        tvOrderId = findViewById(R.id.tvOrderId);
        tvCustomerName = findViewById(R.id.tvCustomerName);
        tvOrderItems = findViewById(R.id.tvOrderItems);
        tvOrderTotal = findViewById(R.id.tvOrderTotal);
        tvDeliveryAddress = findViewById(R.id.tvDeliveryAddress);
        tvOrderStatus = findViewById(R.id.tvOrderStatus);
        tvPaymentStatus = findViewById(R.id.tvPaymentStatus);
        btnBack = findViewById(R.id.btnBack);
        btnUpdateStatus = findViewById(R.id.btnUpdateStatus);
    }

    private void setupOrderDetails() {
        // Get order details from intent
        String orderDetails = getIntent().getStringExtra("orderDetails");

        // Parse order details and set to views
        // This is a simple example - you should implement proper parsing based on your data structure
        if (orderDetails != null) {
            String[] parts = orderDetails.split(" - ");
            if (parts.length >= 2) {
                tvOrderId.setText(parts[0]);
                tvOrderItems.setText(parts[1]);
            }

            // Sample data - replace with actual data from your database
            tvCustomerName.setText("Customer: John Doe");
            tvOrderTotal.setText("Total: ₹350");
            tvDeliveryAddress.setText("Address: 123 Main St, City");
            tvOrderStatus.setText("Status: Pending");
            tvPaymentStatus.setText("Payment: Paid");
        }
    }

    private void setupClickListeners() {
        btnBack.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });

        btnUpdateStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                Intent intent = new Intent(OrderDetailsActivity.this, OrderProcessingActivity.class);
                intent.putExtra("orderId", tvOrderId.getText().toString());
                startActivity(intent);
            }
        });
    }
}