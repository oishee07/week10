package com.example.week_10;

import android.os.Bundle;
import android.widget.Toast;

import androidx.appcompat.app.AppCompatActivity;
import androidx.recyclerview.widget.LinearLayoutManager;
import androidx.recyclerview.widget.RecyclerView;

// ✅ IMPORTANT: Correct R import
import com.example.week_10.R;

import java.util.ArrayList;

public class MainActivity extends AppCompatActivity {

    RecyclerView recyclerView;

    @Override
    protected void onCreate(Bundle savedInstanceState) {
        super.onCreate(savedInstanceState);

        // Set layout
        setContentView(R.layout.activity_main);

        // Initialize RecyclerView
        recyclerView = findViewById(R.id.recyclerView);
        recyclerView.setLayoutManager(new LinearLayoutManager(this));

        // Load movies from JSON
        ArrayList<Movie> movies = JSONUtils.loadMovies(this);

        // Error message if list is empty
        if (movies.isEmpty()) {
            Toast.makeText(this, "Error loading movies", Toast.LENGTH_LONG).show();
        }

        // Set adapter
        MovieAdapter adapter = new MovieAdapter(movies);
        recyclerView.setAdapter(adapter);
    }
}