package com.example.tiffinserviceapp;

import android.content.Intent;
import android.os.Bundle;
import android.view.View;
import androidx.appcompat.app.AppCompatActivity;

public class CustomerHomeActivity extends AppCompatActivity {

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_customer_home);
    }

    // Method to open Restaurant 1 details
    public void openRestaurant1(View view) {
        Intent intent = new Intent(this, Restaurant1DetailsActivity.class);
        startActivity(intent);
    }

    // Method to open Restaurant 2 details
    public void openRestaurant2(View view) {
        Intent intent = new Intent(this, Restaurant2DetailsActivity.class);
        startActivity(intent);
    }

    // Method to open Restaurant 3 details
    public void openRestaurant3(View view) {
        Intent intent = new Intent(this, Restaurant3DetailsActivity.class);
        startActivity(intent);
    }

    // Method to open Restaurant 4 details
    public void openRestaurant4(View view) {
        Intent intent = new Intent(this, Restaurant4DetailsActivity.class);
        startActivity(intent);
    }

    // Method to open Chatbot
    public void openChatbot(View view) {
        Intent intent = new Intent(this, Help.class);
        startActivity(intent);
    }
}
