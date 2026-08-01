package com.example.movie_layout_display_hornkruy.models;

import com.example.movie_layout_display_hornkruy.R;

import java.util.Arrays;
import java.util.List;

public class PropertyModel {
    private String name;
    private double rating;
    private boolean isPremium;
    private int year;
    private int durationMinutes;
    private String ageRating;
    private String genre;
    private String type;
    private int img;

    public PropertyModel(String name, double rating, boolean isPremium, int year,
                      int durationMinutes, String ageRating, String genre, String type, int img) {
        this.name = name;
        this.rating = rating;
        this.isPremium = isPremium;
        this.year = year;
        this.durationMinutes = durationMinutes;
        this.ageRating = ageRating;
        this.genre = genre;
        this.type = type;
        this.img = img;
    }

    public String getName() { return name; }
    public String getRatingStr() { return "★ " + rating; }
    public boolean isPremium() { return isPremium; }
    public String getBadgeLabel() { return isPremium ? "Premium" : "Free"; }
    public String getYearStr() { return String.valueOf(year); }
    public String getDurationStr() { return durationMinutes + " Minutes"; }
    public String getAgeRating() { return ageRating; }
    public String getGenre() { return genre; }
    public String getType() { return type; }
    public int getImg() { return img; }

    public static List<PropertyModel> generateItem() {
        return Arrays.asList(
                new PropertyModel("Spider-Man No Way Home", 4.5, true, 2021, 148, "PG-13", "Action", "Movie", R.drawable.ic_launcher_background),
                new PropertyModel("Riverdale", 4.2, false, 2017, 45, "TV-14", "Drama", "Series", R.drawable.ic_launcher_background),
                new PropertyModel("Life of Pi", 4.7, true, 2012, 127, "PG", "Adventure", "Movie", R.drawable.ic_launcher_background),
                new PropertyModel("The Jungle Book", 4.3, true, 2016, 105, "PG", "Fantasy", "Movie", R.drawable.ic_launcher_background),
                new PropertyModel("Avengers Endgame", 4.8, true, 2019, 181, "PG-13", "Action", "Movie", R.drawable.ic_launcher_background),
                new PropertyModel("Stranger Things", 4.6, false, 2016, 50, "TV-14", "Sci-Fi", "Series", R.drawable.ic_launcher_background),
                new PropertyModel("Interstellar", 4.9, true, 2014, 169, "PG-13", "Sci-Fi", "Movie", R.drawable.ic_launcher_background),
                new PropertyModel("The Batman", 4.4, false, 2022, 176, "PG-13", "Crime", "Movie", R.drawable.ic_launcher_background),
                new PropertyModel("Wednesday", 4.5, true, 2022, 45, "TV-14", "Mystery", "Series", R.drawable.ic_launcher_background),
                new PropertyModel("Avatar The Way of Water", 4.7, true, 2022, 192, "PG-13", "Fantasy", "Movie", R.drawable.ic_launcher_background),
                new PropertyModel("John Wick Chapter 4", 4.6, false, 2023, 169, "R", "Action", "Movie", R.drawable.ic_launcher_background),
                new PropertyModel("Money Heist", 4.8, true, 2017, 60, "TV-MA", "Thriller", "Series", R.drawable.ic_launcher_background),
                new PropertyModel("Inception", 4.9, true, 2010, 148, "PG-13", "Thriller", "Movie", R.drawable.ic_launcher_background),
                new PropertyModel("The Witcher", 4.4, false, 2019, 60, "TV-MA", "Fantasy", "Series", R.drawable.ic_launcher_background)
        );
    }
}
