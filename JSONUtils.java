package com.example.week_10;

import android.content.Context;
import android.util.Log;

import org.json.JSONArray;
import org.json.JSONObject;

import java.io.InputStream;
import java.util.ArrayList;

// Utility class for loading JSON data
public class JSONUtils {

    public static ArrayList<Movie> loadMovies(Context context) {

        ArrayList<Movie> movies = new ArrayList<>();

        try {
            // Open JSON file from assets
            InputStream is = context.getAssets().open("movies.json");

            int size = is.available();
            byte[] buffer = new byte[size];

            is.read(buffer);
            is.close();

            String json = new String(buffer, "UTF-8");

            // Convert string to JSON array
            JSONArray jsonArray = new JSONArray(json);

            // Loop through JSON objects
            for (int i = 0; i < jsonArray.length(); i++) {

                try {
                    JSONObject obj = jsonArray.getJSONObject(i);

                    // Safely extract values
                    String title = obj.optString("title", null);
                    String genre = obj.optString("genre", null);
                    String poster = obj.optString("poster", null);

                    // Safe year parsing
                    int year = obj.optInt("year", -1);

                    // Create Movie object
                    movies.add(new Movie(title, year, genre, poster));

                } catch (Exception e) {
                    // Handles invalid object structure
                    Log.e("JSON_ERROR", "Invalid object: " + e.getMessage());
                }
            }

        } catch (Exception e) {
            // Handles file errors
            Log.e("FILE_ERROR", "File error: " + e.getMessage());
        }

        return movies;
    }
}