package com.example.tiffinserviceapp;

import android.content.Intent;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.View;
import android.widget.Button;
import android.widget.EditText;
import android.widget.TextView;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;

public class PaymentConfirmationActivity extends AppCompatActivity {

    private EditText etAddressInput;
    private Button btnSaveAddress, btnPayOnDelivery;
    private TextView tvSavedAddress, tvTotalAmountToPay;

    private String savedAddress = "";

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_payment_confirmation);

        etAddressInput = findViewById(R.id.etAddressInput);
        btnSaveAddress = findViewById(R.id.btnSaveAddress);
        tvSavedAddress = findViewById(R.id.tvSavedAddress);
        btnPayOnDelivery = findViewById(R.id.btnPayOnDelivery);
        tvTotalAmountToPay = findViewById(R.id.tvTotalAmountToPay);

        // Get the total amount from the previous activity
        double totalAmount = getIntent().getDoubleExtra("totalAmount", 0.0);
        tvTotalAmountToPay.setText("Total Amount to Pay: ₹" + String.format("%.2f", totalAmount));

        // Save Address button click listener
        btnSaveAddress.setOnClickListener(v -> {
            String address = etAddressInput.getText().toString();
            if (!TextUtils.isEmpty(address)) {
                savedAddress = address;
                tvSavedAddress.setText("Saved Address: " + savedAddress);
                etAddressInput.setVisibility(View.GONE);
                btnSaveAddress.setVisibility(View.GONE);
                btnPayOnDelivery.setVisibility(View.VISIBLE);
            } else {
                Toast.makeText(PaymentConfirmationActivity.this, "Please enter an address!", Toast.LENGTH_SHORT).show();
            }
        });

        btnPayOnDelivery.setOnClickListener(v -> {
            // Handle order confirmation and Pay on Delivery action
            Toast.makeText(PaymentConfirmationActivity.this, "Order placed for Pay on Delivery!", Toast.LENGTH_SHORT).show();

            // Navigate to the OrderPlacedActivity
            Intent intent = new Intent(PaymentConfirmationActivity.this, OrderPlacedActivity.class);
            intent.putExtra("address", savedAddress);
            intent.putExtra("totalAmount", totalAmount);
            startActivity(intent);
        });

    }
}
