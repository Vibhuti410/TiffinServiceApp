// OrderProcessingActivity.java
package com.example.tiffinserviceapp;

import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import android.widget.RadioGroup;
import android.widget.TextView;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;

public class OrderProcessingActivity extends AppCompatActivity {

    private TextView tvOrderInfo;
    private RadioGroup rgOrderStatus;
    private Button btnUpdateStatus;
    private Button btnCancel;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_order_processing);

        initializeViews();
        setupOrderInfo();
        setupClickListeners();
    }

    private void initializeViews() {
        tvOrderInfo = findViewById(R.id.tvOrderInfo);
        rgOrderStatus = findViewById(R.id.rgOrderStatus);
        btnUpdateStatus = findViewById(R.id.btnUpdateStatus);
        btnCancel = findViewById(R.id.btnCancel);
    }

    private void setupOrderInfo() {
        String orderDetails = getIntent().getStringExtra("orderDetails");
        if (orderDetails != null) {
            tvOrderInfo.setText(orderDetails);
        }
    }

    private void setupClickListeners() {
        btnUpdateStatus.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                updateOrderStatus();
            }
        });

        btnCancel.setOnClickListener(new View.OnClickListener() {
            @Override
            public void onClick(View v) {
                finish();
            }
        });
    }

    private void updateOrderStatus() {
        int selectedId = rgOrderStatus.getCheckedRadioButtonId();
        String newStatus = "";

        if (selectedId == R.id.rbAccepted) {
            newStatus = "Accepted";
        } else if (selectedId == R.id.rbPreparing) {
            newStatus = "Preparing";
        } else if (selectedId == R.id.rbReady) {
            newStatus = "Ready for Delivery";
        } else if (selectedId == R.id.rbDelivered) {
            newStatus = "Delivered";
        }

        if (!newStatus.isEmpty()) {
            // Here you would typically update the status in your database
            Toast.makeText(this, "Order status updated to: " + newStatus, Toast.LENGTH_SHORT).show();
            setResult(RESULT_OK);
            finish();
        } else {
            Toast.makeText(this, "Please select a status", Toast.LENGTH_SHORT).show();
        }
    }
}