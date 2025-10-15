package com.example.tiffinserviceapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class VendorHomeActivity extends AppCompatActivity {

    private Button btnMenuManagement;
    private Button btnOrderManagement;
    private Button btnProfileManagement;
    private Button btnOrderSummary;
    private Button btnRevenueTracking;
    private Button btnLogout;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_vendor_home);

        // Initialize views
        btnMenuManagement = findViewById(R.id.btnMenuManagement);
        btnOrderManagement = findViewById(R.id.btnOrderManagement);
        btnProfileManagement = findViewById(R.id.btnProfileManagement);
        btnOrderSummary = findViewById(R.id.btnOrderSummary);
        btnRevenueTracking = findViewById(R.id.btnRevenueTracking);

        // Set up click listeners
        btnMenuManagement.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(VendorHomeActivity.this, MenuManagementActivity.class));
            }
        });

        btnOrderManagement.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(VendorHomeActivity.this, OrderManagementActivity.class));
            }
        });

        btnProfileManagement.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(VendorHomeActivity.this, ProfileManagementActivity.class));
            }
        });

        btnOrderSummary.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(VendorHomeActivity.this, OrderSummaryActivity.class));
            }
        });

        btnRevenueTracking.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                startActivity(new Intent(VendorHomeActivity.this, RevenueTrackingActivity.class));
            }
        });
    }
}
