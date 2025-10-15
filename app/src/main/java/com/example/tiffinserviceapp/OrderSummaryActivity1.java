package com.example.tiffinserviceapp;

import android.content.Intent;
import android.os.Bundle;
import android.widget.Button;
import android.widget.TextView;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;
import java.util.List;

public class OrderSummaryActivity1 extends AppCompatActivity {

    private RecyclerView recyclerViewOrderSummary;
    private TextView tvSubtotal, tvGST, tvDeliveryCharges, tvTotalAmount;
    private Button btnConfirmOrder;

    private double subtotal = 0.0;
    private static final double GST_PERCENTAGE = 18.0;
    private static final double DELIVERY_CHARGES = 50.0; // Fixed delivery charge in rupees

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_summary1);

        recyclerViewOrderSummary = findViewById(R.id.recyclerViewOrderSummary);
        tvSubtotal = findViewById(R.id.tvSubtotal);
        tvGST = findViewById(R.id.tvGST);
        tvDeliveryCharges = findViewById(R.id.tvDeliveryCharges);
        tvTotalAmount = findViewById(R.id.tvTotalAmount);
        btnConfirmOrder = findViewById(R.id.btnConfirmOrder);

        // Get the order details from the previous activity
        List<MenuItem> orderedItems = (ArrayList<MenuItem>) getIntent().getSerializableExtra("orderedItems");

        // Calculate the subtotal
        for (MenuItem item : orderedItems) {
            subtotal += item.getPrice() * item.getQuantity();
        }

        double gstAmount = (subtotal * GST_PERCENTAGE) / 100;
        double totalAmount = subtotal + gstAmount + DELIVERY_CHARGES;

        // Display the calculated values
        tvSubtotal.setText("Subtotal: ₹" + String.format("%.2f", subtotal));
        tvGST.setText("GST (18%): ₹" + String.format("%.2f", gstAmount));
        tvDeliveryCharges.setText("Delivery Charges: ₹" + String.format("%.2f", DELIVERY_CHARGES));
        tvTotalAmount.setText("Total Amount to Pay: ₹" + String.format("%.2f", totalAmount));

        // Initialize RecyclerView with the ordered items
        recyclerViewOrderSummary.setLayoutManager(new LinearLayoutManager(this));
        OrderSummaryAdapter adapter = new OrderSummaryAdapter(orderedItems);
        recyclerViewOrderSummary.setAdapter(adapter);

        // Confirm order button click listener
        btnConfirmOrder.setOnClickListener(v -> {
            // Navigate to PaymentConfirmationActivity
            Intent intent = new Intent(OrderSummaryActivity1.this, PaymentConfirmationActivity.class);
            intent.putExtra("totalAmount", totalAmount);
            startActivity(intent);
        });
    }
}
