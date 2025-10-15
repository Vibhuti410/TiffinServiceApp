package com.example.tiffinserviceapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.Button;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class RestaurantMenuAdapter extends RecyclerView.Adapter<RestaurantMenuAdapter.MenuViewHolder> {

    private List<MenuItem> menuItems;
    private OnItemAddListener onItemAddListener;

    // Update interface to pass the full MenuItem object
    public interface OnItemAddListener {
        void onItemAdd(MenuItem item);
    }

    public RestaurantMenuAdapter(List<MenuItem> menuItems, OnItemAddListener onItemAddListener) {
        this.menuItems = menuItems;
        this.onItemAddListener = onItemAddListener;
    }

    @NonNull
    @Override
    public MenuViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.restaurant_menu_item, parent, false);
        return new MenuViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull MenuViewHolder holder, int position) {
        MenuItem item = menuItems.get(position);

        // Set item details to the view
        holder.itemName.setText(item.getName());
        holder.itemDescription.setText(item.getDescription());
        holder.itemPrice.setText("₹" + String.format("%.2f", item.getPrice()));

        // Handle add button click: pass the full MenuItem object instead of just price
        holder.addButton.setOnClickListener(v -> {
            onItemAddListener.onItemAdd(item); // Pass the entire MenuItem object
        });
    }

    @Override
    public int getItemCount() {
        return menuItems.size();
    }

    public static class MenuViewHolder extends RecyclerView.ViewHolder {

        TextView itemName, itemDescription, itemPrice;
        ImageView itemImage;
        Button addButton;

        public MenuViewHolder(@NonNull View itemView) {
            super(itemView);
            itemName = itemView.findViewById(R.id.item_name);
            itemDescription = itemView.findViewById(R.id.item_description);
            itemPrice = itemView.findViewById(R.id.item_price);
            itemImage = itemView.findViewById(R.id.item_image);
            addButton = itemView.findViewById(R.id.add_button);
        }
    }
}
