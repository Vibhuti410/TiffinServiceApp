package com.example.tiffinserviceapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import android.widget.Button;
import androidx.appcompat.app.AppCompatActivity;

public class RoleSelectionActivity extends AppCompatActivity {

    private Button btnVendor, btnCustomer;
    private String username;
    private DatabaseHelper dbHelper;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_role_selection);

        btnVendor = findViewById(R.id.btnVendor);
        btnCustomer = findViewById(R.id.btnCustomer);
        dbHelper = new DatabaseHelper(this);

        username = getIntent().getStringExtra("USERNAME");

        btnVendor.setOnClickListener(v -> {
            dbHelper.updateUserRole(username, "VENDOR");
            startActivity(new Intent(RoleSelectionActivity.this, VendorHomeActivity.class));
            finish();
        });

        btnCustomer.setOnClickListener(v -> {
            dbHelper.updateUserRole(username, "CUSTOMER");
            startActivity(new Intent(RoleSelectionActivity.this, CustomerHomeActivity.class));
            finish();
        });
    }
}
