package com.example.tiffinserviceapp;

import android.os.Bundle;
import android.widget.Toast;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import java.util.ArrayList;

public class FinalMenuActivity extends AppCompatActivity {

    private RecyclerView rvFinalMenuItems;
    private MenuItemAdapter adapter;
    private ArrayList<MenuItem> menuItems;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_final_menu);

        rvFinalMenuItems = findViewById(R.id.rvFinalMenuItems);

        // Get the menu items from the Intent
        menuItems = getIntent().getParcelableArrayListExtra("menuItems");

        if (menuItems != null && !menuItems.isEmpty()) {
            adapter = new MenuItemAdapter(menuItems);
            rvFinalMenuItems.setLayoutManager(new LinearLayoutManager(this));
            rvFinalMenuItems.setAdapter(adapter);
        } else {
            Toast.makeText(this, "No menu items to display", Toast.LENGTH_SHORT).show();
        }
    }
}
