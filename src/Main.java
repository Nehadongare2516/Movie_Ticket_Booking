import java.util.ArrayList;
import java.util.List;

/**
 * Entry point of the Movie Ticket Booking System.
 */
public class Main {
    public static void main(String[] args) {
        // Initialize movies (at least 5)
        List<Movie> movies = new ArrayList<>();

        // 30 seats per movie as required
        int seatsPerMovie = 30;

        movies.add(new Movie("The Shawshank Redemption", 12.50, seatsPerMovie));
        movies.add(new Movie("The Dark Knight", 15.00, seatsPerMovie));
        movies.add(new Movie("Inception", 13.75, seatsPerMovie));
        movies.add(new Movie("Interstellar", 14.25, seatsPerMovie));
        movies.add(new Movie("The Matrix", 11.99, seatsPerMovie));

        BookingSystem system = new BookingSystem(movies);
        system.run();
    }
}

