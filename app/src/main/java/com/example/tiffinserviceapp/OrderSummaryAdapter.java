package com.example.tiffinserviceapp;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class OrderSummaryAdapter extends RecyclerView.Adapter<OrderSummaryAdapter.OrderSummaryViewHolder> {

    private final List<MenuItem> orderedItems;

    public OrderSummaryAdapter(List<MenuItem> orderedItems) {
        this.orderedItems = orderedItems;
    }

    @NonNull
    @Override
    public OrderSummaryViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_order_summary, parent, false);
        return new OrderSummaryViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull OrderSummaryViewHolder holder, int position) {
        MenuItem item = orderedItems.get(position);
        holder.tvItemName.setText(item.getName());
        holder.tvItemPrice.setText("$" + String.format("%.2f", item.getPrice()));
        holder.tvItemQuantity.setText("x" + item.getQuantity());
    }

    @Override
    public int getItemCount() {
        return orderedItems.size();
    }

    public static class OrderSummaryViewHolder extends RecyclerView.ViewHolder {
        TextView tvItemName, tvItemQuantity, tvItemPrice;

        public OrderSummaryViewHolder(@NonNull View itemView) {
            super(itemView);
            tvItemName = itemView.findViewById(R.id.tvItemName);
            tvItemQuantity = itemView.findViewById(R.id.tvItemQuantity);
            tvItemPrice = itemView.findViewById(R.id.tvItemPrice);
        }
    }
}
