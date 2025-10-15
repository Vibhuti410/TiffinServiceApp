package com.example.tiffinserviceapp;

import android.os.Bundle;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;

public class OrderPlacedActivity extends AppCompatActivity {

    private TextView tvOrderPlacedMessage, tvAddress, tvTotalAmount;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_placed);

        tvOrderPlacedMessage = findViewById(R.id.tvOrderPlacedMessage);
        tvAddress = findViewById(R.id.tvAddress);
        tvTotalAmount = findViewById(R.id.tvTotalAmount);

        // Get the address and total amount passed from the previous activity
        String address = getIntent().getStringExtra("address");
        double totalAmount = getIntent().getDoubleExtra("totalAmount", 0.0);

        // Display the order confirmation details
        tvOrderPlacedMessage.setText("Your order has been placed successfully!");
        tvAddress.setText("Delivery Address: " + address);
        tvTotalAmount.setText("Total Amount to Pay: ₹" + String.format("%.2f", totalAmount));
    }
}
