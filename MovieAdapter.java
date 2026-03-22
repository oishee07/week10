package com.example.week_10;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.TextView;

import androidx.recyclerview.widget.RecyclerView;

import java.util.ArrayList;

// Adapter for RecyclerView
public class MovieAdapter extends RecyclerView.Adapter<MovieAdapter.ViewHolder> {

    private ArrayList<Movie> movies;

    public MovieAdapter(ArrayList<Movie> movies) {
        this.movies = movies;
    }

    // ViewHolder class (holds item views)
    public static class ViewHolder extends RecyclerView.ViewHolder {

        TextView title, year, genre;

        public ViewHolder(View view) {
            super(view);

            // Link UI elements
            title = view.findViewById(R.id.title);
            year = view.findViewById(R.id.year);
            genre = view.findViewById(R.id.genre);
        }
    }

    // Create view
    @Override
    public ViewHolder onCreateViewHolder(ViewGroup parent, int viewType) {

        View view = LayoutInflater.from(parent.getContext())
                .inflate(R.layout.movie_item, parent, false);

        return new ViewHolder(view);
    }

    // Bind data to views
    @Override
    public void onBindViewHolder(ViewHolder holder, int position) {

        Movie movie = movies.get(position);

        holder.title.setText(movie.getTitle());
        holder.genre.setText(movie.getGenre());

        // Handle missing year
        if (movie.getYear() == -1) {
            holder.year.setText("Unknown Year");
        } else {
            holder.year.setText(String.valueOf(movie.getYear()));
        }
    }

    @Override
    public int getItemCount() {
        return movies.size();
    }
}
