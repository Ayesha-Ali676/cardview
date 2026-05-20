package com.example.recyclerviewdemo;

import android.os.Bundle;
import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

import com.example.recyclerviewdemo.adapters.FoodAdapter;
import com.example.recyclerviewdemo.models.FoodModel;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    private RecyclerView recyclerView;
    private FoodAdapter foodAdapter;
    
    // ArrayList is a resizable array used to store our dynamic list of FoodModels
    private ArrayList<FoodModel> foodList;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);
        setContentView(R.layout.activity_main);

        // 1. Initialize RecyclerView by finding it from the XML layout
        recyclerView = findViewById(R.id.recyclerView);

        // 2. Set LayoutManager
        // The LayoutManager tells the RecyclerView HOW to display the items.
        // LinearLayoutManager displays items in a standard 1D list (Vertical or Horizontal).
        recyclerView.setLayoutManager(new LinearLayoutManager(this));
        
        /* 
         * Note for students: Other common LayoutManagers include:
         * - GridLayoutManager(this, 2): Displays items in a 2D grid (like a photo gallery)
         * - StaggeredGridLayoutManager(2, StaggeredGridLayoutManager.VERTICAL): Displays items in a staggered grid (like Pinterest)
         */

        // 3. Initialize the ArrayList
        foodList = new ArrayList<>();
        
        // 4. Add data items to the list
        // Note: Ensure you have these placeholder images (burger, pizza, etc.) in your res/drawable folder
        foodList.add(new FoodModel(R.drawable.burger, "Delicious Burger"));
        foodList.add(new FoodModel(R.drawable.pizza, "Cheese Pizza"));
        foodList.add(new FoodModel(R.drawable.fries, "French Fries"));
        foodList.add(new FoodModel(R.drawable.donut, "Sweet Donut"));
        foodList.add(new FoodModel(R.drawable.hotdog, "Classic Hot Dog"));

        // 5. Initialize the Adapter
        // We pass 'this' as the Context, and our 'foodList' ArrayList
        foodAdapter = new FoodAdapter(this, foodList);

        // 6. Attach the Adapter to the RecyclerView
        recyclerView.setAdapter(foodAdapter);
    }
}
