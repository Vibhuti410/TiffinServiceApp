package com.example.tiffinserviceapp;

import android.content.Intent;
import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import android.widget.Button;
import android.widget.TextView;

import java.util.ArrayList;
import java.util.List;

public class Restaurant1DetailsActivity extends AppCompatActivity {

    private RecyclerView recyclerViewMenuItems;
    private TextView totalPriceView;
    private Button proceedButton;
    private double totalPrice = 0.0;
    private List<MenuItem> orderedItems = new ArrayList<>();

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_restaurant1_details);

        recyclerViewMenuItems = findViewById(R.id.recyclerViewMenuItems);
        totalPriceView = findViewById(R.id.total_price);
        proceedButton = findViewById(R.id.btnProceed);

        // Initialize RecyclerView with adapter
        recyclerViewMenuItems.setLayoutManager(new LinearLayoutManager(this));
        RestaurantMenuAdapter adapter = new RestaurantMenuAdapter(getMenuItems(), this::onItemAdded);
        recyclerViewMenuItems.setAdapter(adapter);

        proceedButton.setOnClickListener(v -> {
            Intent intent = new Intent(Restaurant1DetailsActivity.this, OrderSummaryActivity1.class);
            intent.putExtra("orderedItems", (ArrayList<MenuItem>) getOrderedItems()); // Pass ordered items
            startActivity(intent);
        });
    }

    // This method is called when an item is added to the order
    private void onItemAdded(MenuItem item) {
        boolean itemExists = false;

        // Check if the item already exists in the list, update quantity if it does
        for (MenuItem orderedItem : orderedItems) {
            if (orderedItem.getName().equals(item.getName())) {
                orderedItem.setQuantity(orderedItem.getQuantity() + 1); // Increase quantity
                itemExists = true;
                break;
            }
        }

        // If the item does not exist, add it to the list
        if (!itemExists) {
            orderedItems.add(item);
        }

        // Update the total price
        totalPrice += item.getPrice(); // Multiply by quantity if necessary
        totalPriceView.setText("Total: ₹" + String.format("%.2f", totalPrice));
    }

    // This method returns the list of ordered items
    private List<MenuItem> getOrderedItems() {
        return orderedItems;
    }

    // This method provides the menu items (mock data)
    private List<MenuItem> getMenuItems() {
        return MenuItem.createSampleMenu();
    }
}
