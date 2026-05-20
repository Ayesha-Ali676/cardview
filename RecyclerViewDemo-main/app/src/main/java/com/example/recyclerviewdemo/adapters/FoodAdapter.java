package com.example.recyclerviewdemo.adapters;

import android.content.Context;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.ImageView;
import android.widget.TextView;
import androidx.annotation.NonNull;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recyclerviewdemo.R;
import com.example.recyclerviewdemo.models.FoodModel;

import java.util.ArrayList;

/**
 * Adapter Class (FoodAdapter)
 * The Adapter acts as a bridge between the data source (ArrayList) and the RecyclerView.
 * It is responsible for creating the individual item views and binding the data to them.
 */
public class FoodAdapter extends RecyclerView.Adapter<FoodAdapter.ViewHolder> {

    // Context is used to access application-specific resources and classes (like LayoutInflater)
    private Context context;
    
    // ArrayList holds the dynamic list of data we want to display
    private ArrayList<FoodModel> foodList;

    // Constructor: Receives the Context and the Data (ArrayList) from MainActivity
    public FoodAdapter(Context context, ArrayList<FoodModel> foodList) {
        this.context = context;
        this.foodList = foodList;
    }

    /**
     * onCreateViewHolder:
     * This method is called when RecyclerView needs a new ViewHolder of the given type to represent an item.
     * It creates the view from the XML layout file (sample_recyclerview.xml).
     */
    @NonNull
    @Override
    public ViewHolder onCreateViewHolder(@NonNull ViewGroup parent, int viewType) {
        // Explicitly using LayoutInflater.from(context) as requested
        View view = LayoutInflater.from(context).inflate(R.layout.sample_recyclerview, parent, false);
        return new ViewHolder(view);
    }

    /**
     * onBindViewHolder:
     * This method is called by RecyclerView to display the data at the specified position.
     * We use the 'position' parameter to find the correct item in our ArrayList.
     */
    @Override
    public void onBindViewHolder(@NonNull ViewHolder holder, int position) {
        // Extract the specific food item based on its position in the list
        FoodModel currentFood = foodList.get(position);
        
        // Bind (attach) the data to the UI elements (ImageView and TextView)
        holder.foodImage.setImageResource(currentFood.getImage());
        holder.foodName.setText(currentFood.getName());
    }

    /**
     * getItemCount:
     * Returns the total number of items in the data set held by the adapter.
     */
    @Override
    public int getItemCount() {
        return foodList.size();
    }

    /**
     * ViewHolder Class:
     * A ViewHolder describes an item view and metadata about its place within the RecyclerView.
     * Its main purpose is to cache the UI components (ImageView, TextView) so we don't have to 
     * repeatedly call findViewById(), which is an expensive and slow operation.
     */
    public static class ViewHolder extends RecyclerView.ViewHolder {
        ImageView foodImage;
        TextView foodName;

        public ViewHolder(@NonNull View itemView) {
            super(itemView);
            // Initialize views from the item layout (sample_recyclerview.xml)
            foodImage = itemView.findViewById(R.id.imageViewFood);
            foodName = itemView.findViewById(R.id.textViewFoodName);
        }
    }
}
