package com.example.baker_mvvm;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;

import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import java.util.List;

public class CoffeeAdapter extends RecyclerView.Adapter<CoffeeAdapter.CoffeeViewHolder> {

    private final List<CoffeeProduct> coffeeProducts;

    public CoffeeAdapter(List<CoffeeProduct> coffeeProducts) {
        this.coffeeProducts = coffeeProducts;
    }

    @NonNull
    @Override
    public CoffeeViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        View view = LayoutInflater.from(parent.getContext()).inflate(R.layout.item_coffee, parent, false);
        return new CoffeeViewHolder(view);
    }

    @Override
    public void onBindViewHolder(@NonNull CoffeeViewHolder holder, int position) {
        CoffeeProduct coffeeProduct = coffeeProducts.get(position);
        holder.name.setText(coffeeProduct.getName());
        holder.description.setText(coffeeProduct.getDescription());
        holder.price.setText(coffeeProduct.getPrice());
        holder.image.setImageResource(coffeeProduct.getImageResId());
    }

    @Override
    public int getItemCount() {
        return coffeeProducts.size();
    }

    static class CoffeeViewHolder extends RecyclerView.ViewHolder {
        TextView name;
        TextView description;
        TextView price;
        ImageView image;

        public CoffeeViewHolder(@NonNull View itemView) {
            super(itemView);
            name = itemView.findViewById(R.id.coffee_name);
            description = itemView.findViewById(R.id.coffee_description);
            price = itemView.findViewById(R.id.coffee_price);
            image = itemView.findViewById(R.id.coffee_image);
        }
    }
}
