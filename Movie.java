/** Holds the info of one movie card. */
public class Movie {
    public final String title;
    public final String posterPath; // picture shown on the card
    public final String videoPath;  // video file played by "Play Trailer"

    public Movie(String title, String posterPath, String videoPath) {
        this.title = title;
        this.posterPath = posterPath;
        this.videoPath = videoPath;
    }
}
