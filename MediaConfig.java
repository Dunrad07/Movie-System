import java.util.ArrayList;
import java.util.List;

/**
 * EDIT THIS FILE to change the pictures and videos.
 * Paths are relative to your project folder (the folder you run the program from).
 * If a picture is missing, the app shows a gray placeholder instead of crashing.
 */
public class MediaConfig {

    // Sidebar logo
    public static final String LOGO = "images/logo.png";

    // Big banner picture at the top of the movies page
    public static final String BANNER = "images/banner.jpg";

    // Ads shown in the sidebar (add or remove lines as you like)
    public static final String[] ADS = {
            "images/ad1.jpg",
            "images/ad2.jpg",
            "images/ad3.jpg"
    };

    /** The movie cards: title, poster picture, video file (.mp4). Add or change lines here. */
    public static List<Movie> getMovies() {
        List<Movie> movies = new ArrayList<>();
        movies.add(new Movie("Iron Man (2008)", "images/ironman.jpg", "videos/ironman.mp4"));
        movies.add(new Movie("The Incredible Hulk (2008)",       "images/hulk.jpg", "videos/hulk.mp4"));
        movies.add(new Movie("Iron Man 2 (2010)",              "images/ironman2.jpg",    "videos/ironman2.mp4"));
        movies.add(new Movie("Thor (2011)",          "images/thor.jpg", "videos/thor.mp4"));
        return movies;
    }
}
