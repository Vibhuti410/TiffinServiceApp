package com.example.tiffinserviceapp;

import android.app.Activity;
import android.app.Dialog;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.provider.MediaStore;
import android.view.View;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.Switch;
import android.widget.Toast;
import androidx.annotation.Nullable;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.material.textfield.TextInputEditText;
import java.util.ArrayList;
import java.util.List;

public class MenuManagementActivity extends AppCompatActivity {

    private static final int PICK_IMAGE_REQUEST = 1;
    private RecyclerView rvMenuItems;
    private Button btnAddMenuItem, btnSaveMenu;
    private List<MenuItem> menuItems;
    private MenuItemAdapter adapter;
    private Uri selectedImageUri;
    private Dialog currentDialog;
    private ImageView currentImageView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_menu_management);

        // Initialize views
        rvMenuItems = findViewById(R.id.rvMenuItems);
        btnAddMenuItem = findViewById(R.id.btnAddMenuItem);
        btnSaveMenu = findViewById(R.id.btnSaveMenu);

        // Initialize menu items list
        menuItems = new ArrayList<>();

        // Set up RecyclerView with adapter
        adapter = new MenuItemAdapter(menuItems);
        rvMenuItems.setLayoutManager(new LinearLayoutManager(this));
        rvMenuItems.setAdapter(adapter);

        btnAddMenuItem.setOnClickListener(v -> openAddMenuItemDialog());

        // Save Menu button click listener
        btnSaveMenu.setOnClickListener(v -> {
            if (!menuItems.isEmpty()) {
                // Pass the menu items to FinalMenuActivity
                Intent intent = new Intent(MenuManagementActivity.this, FinalMenuActivity.class);
                intent.putParcelableArrayListExtra("menuItems", new ArrayList<>(menuItems));
                startActivity(intent);
            } else {
                Toast.makeText(MenuManagementActivity.this, "Add at least one menu item before saving!", Toast.LENGTH_SHORT).show();
            }
        });
    }

    private void openAddMenuItemDialog() {
        currentDialog = new Dialog(this);
        currentDialog.setContentView(R.layout.dialog_add_menu_item);

        // Initialize dialog views
        TextInputEditText etFoodName = currentDialog.findViewById(R.id.etFoodName);
        TextInputEditText etDescription = currentDialog.findViewById(R.id.etDescription);
        TextInputEditText etPrice = currentDialog.findViewById(R.id.etPrice);
        currentImageView = currentDialog.findViewById(R.id.ivFoodImage);
        Button btnUploadImage = currentDialog.findViewById(R.id.btnUploadImage);
        Switch switchAvailability = currentDialog.findViewById(R.id.switchAvailability);
        Button btnSave = currentDialog.findViewById(R.id.btnSave);
        Button btnCancel = currentDialog.findViewById(R.id.btnCancel);

        // Reset selectedImageUri for new dialog
        selectedImageUri = null;

        // Handle image upload
        btnUploadImage.setOnClickListener(v -> {
            Intent intent = new Intent(Intent.ACTION_PICK, MediaStore.Images.Media.EXTERNAL_CONTENT_URI);
            startActivityForResult(intent, PICK_IMAGE_REQUEST);
        });

        // Handle save button
        btnSave.setOnClickListener(v -> {
            // Validate inputs
            String name = etFoodName.getText().toString().trim();
            String description = etDescription.getText().toString().trim();
            String priceStr = etPrice.getText().toString().trim();

            if (name.isEmpty() || description.isEmpty() || priceStr.isEmpty()) {
                Toast.makeText(this, "Please fill all fields", Toast.LENGTH_SHORT).show();
                return;
            }

            try {
                double price = Double.parseDouble(priceStr);

                // Create new menu item
                MenuItem newItem = new MenuItem(
                        1L, // Replace with actual vendor ID
                        name,
                        selectedImageUri != null ? selectedImageUri.toString() : "",
                        description,
                        price,
                        switchAvailability.isChecked()
                );

                // Add to list and notify adapter
                menuItems.add(newItem);
                adapter.notifyItemInserted(menuItems.size() - 1);

                // Close dialog
                currentDialog.dismiss();
                Toast.makeText(this, "Menu item added successfully", Toast.LENGTH_SHORT).show();

            } catch (NumberFormatException e) {
                Toast.makeText(this, "Please enter a valid price", Toast.LENGTH_SHORT).show();
            }
        });

        // Handle cancel button
        btnCancel.setOnClickListener(v -> currentDialog.dismiss());

        currentDialog.show();
    }

    @Override
    protected void onActivityResult(int requestCode, int resultCode, @Nullable Intent data) {
        super.onActivityResult(requestCode, resultCode, data);
        if (requestCode == PICK_IMAGE_REQUEST && resultCode == Activity.RESULT_OK && data != null) {
            selectedImageUri = data.getData();
            if (currentImageView != null) {
                currentImageView.setImageURI(selectedImageUri);
            }
        }
    }

    @Override
    protected void onDestroy() {
        super.onDestroy();
        if (currentDialog != null && currentDialog.isShowing()) {
            currentDialog.dismiss();
        }
    }
}
