import java.util.ArrayList;
import java.util.Arrays;
import java.util.InputMismatchException;
import java.util.List;
import java.util.Scanner;

/**
 * Core console application logic for movie selection, booking, receipt, and cancellation.
 */
public class BookingSystem {
    private final List<Movie> movies;
    private final Scanner scanner;

    public BookingSystem(List<Movie> movies) {
        this.movies = movies;
        this.scanner = new Scanner(System.in);
    }

    /**
     * Runs the system with a menu loop.
     */
    public void run() {
        boolean running = true;

        while (running) {
            printMainMenu();

            int choice = readIntInRange(1, 4);
            switch (choice) {
                case 1:
                    bookTicketsFlow();
                    break;
                case 2:
                    cancelTicketsFlow();
                    break;
                case 3:
                    displayMoviesAndAvailability();
                    break;
                case 4:
                    running = false;
                    System.out.println("Exiting... Thank you!");
                    break;
                default:
                    // Should never happen because we restrict range.
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    private void printMainMenu() {
        System.out.println("\n==============================");
        System.out.println(" Movie Ticket Booking System");
        System.out.println("==============================");
        System.out.println("1. Book tickets");
        System.out.println("2. Cancel tickets");
        System.out.println("3. View movies & seat availability");
        System.out.println("4. Exit");
        System.out.print("Enter your choice (1-4): ");
    }

    private void displayMoviesAndAvailability() {
        System.out.println("\n--- Movies ---");
        for (int i = 0; i < movies.size(); i++) {
            Movie movie = movies.get(i);
            System.out.printf("%d. %s | Price: $%.2f | %s\n",
                    i + 1,
                    movie.getName(),
                    movie.getPricePerTicket(),
                    movie.getAvailabilitySummary());
        }
        System.out.println();
    }

    private void bookTicketsFlow() {
        System.out.println("\n--- Booking ---");
        displayMoviesAndAvailability();

        int movieIndex = readMovieIndex();
        Movie selectedMovie = movies.get(movieIndex);

        System.out.println("Selected Movie: " + selectedMovie.getName());

        int[] requestedSeats = readSeatNumbers(selectedMovie);

        // Attempt booking (prevents double booking)
        boolean booked = selectedMovie.bookSeats(requestedSeats);
        if (!booked) {
            // Identify which seat caused the failure for a clearer message
            System.out.println("Booking failed. One or more seats are already booked or invalid.");
            System.out.println("Current status: " + selectedMovie.getAvailabilitySummary());
            return;
        }

        double total = selectedMovie.calculateTotal(requestedSeats);

        // Print receipt
        printReceipt(selectedMovie.getName(), requestedSeats, requestedSeats.length, total);

        // Display updated availability
        System.out.println("Updated availability: " + selectedMovie.getAvailabilitySummary());
    }

    private void cancelTicketsFlow() {
        System.out.println("\n--- Cancellation ---");
        displayMoviesAndAvailability();

        int movieIndex = readMovieIndex();
        Movie selectedMovie = movies.get(movieIndex);

        System.out.println("Selected Movie: " + selectedMovie.getName());

        int[] seatsToCancel = readSeatNumbersAllowBookedOnly(selectedMovie);

        boolean canceled = selectedMovie.cancelSeats(seatsToCancel);
        if (!canceled) {
            System.out.println("Cancellation failed. One or more seats were not booked (or invalid seat numbers provided).");
            System.out.println("Current booked seats: " + selectedMovie.getBookedSeatsSummary());
            return;
        }

        double refund = selectedMovie.calculateTotal(seatsToCancel);

        System.out.println("Cancellation successful.");
        System.out.printf("Canceled %d ticket(s). Amount refunded: $%.2f\n",
                seatsToCancel.length, refund);

        // Display updated availability
        System.out.println("Updated availability: " + selectedMovie.getAvailabilitySummary());
    }

    private int[] readSeatNumbers(Movie movie) {
        System.out.print("How many seats do you want to book? (1-" + movie.getSeatCount() + "): ");
        int count = readIntInRange(1, movie.getSeatCount());

        int[] seats = new int[count];
        System.out.println("Enter seat numbers (1-" + movie.getSeatCount() + ") separated by spaces:");

        for (int i = 0; i < count; i++) {
            System.out.print("Seat " + (i + 1) + ": ");
            seats[i] = readIntInRange(1, movie.getSeatCount());
        }

        // Ensure uniqueness inside user's request (prevents booking duplicates in same request)
        ensureNoDuplicates(seats);

        Arrays.sort(seats);
        return seats;
    }

    private int[] readSeatNumbersAllowBookedOnly(Movie movie) {
        System.out.print("How many seats do you want to cancel? (1-" + movie.getSeatCount() + "): ");
        int count = readIntInRange(1, movie.getSeatCount());

        int[] seats = new int[count];
        System.out.println("Enter seat numbers to cancel (1-" + movie.getSeatCount() + ") separated by spaces:");

        for (int i = 0; i < count; i++) {
            System.out.print("Seat " + (i + 1) + ": ");
            seats[i] = readIntInRange(1, movie.getSeatCount());
        }

        ensureNoDuplicates(seats);

        Arrays.sort(seats);
        return seats;
    }

    private void ensureNoDuplicates(int[] seats) {
        // If duplicates exist in a single request, treat it as invalid input.
        for (int i = 0; i < seats.length; i++) {
            for (int j = i + 1; j < seats.length; j++) {
                if (seats[i] == seats[j]) {
                    throw new IllegalArgumentException("Duplicate seat numbers detected in your request.");
                }
            }
        }
    }

    private int readMovieIndex() {
        int movieChoice;
        int max = movies.size();

        while (true) {
            System.out.print("Select a movie (1-" + max + "): ");
            try {
                movieChoice = readIntInRange(1, max);
                return movieChoice - 1;
            } catch (IllegalArgumentException ex) {
                System.out.println("Invalid input: " + ex.getMessage());
            }
        }
    }

    /**
     * Reads an integer from the user and enforces it to be within [min, max].
     */
    private int readIntInRange(int min, int max) {
        while (true) {
            try {
                int value = readInt();
                if (value < min || value > max) {
                    System.out.print("Value must be between " + min + " and " + max + ". Re-enter: ");
                    continue;
                }
                return value;
            } catch (InputMismatchException ex) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }

    private int readInt() {
        while (true) {
            try {
                String line = scanner.nextLine().trim();
                return Integer.parseInt(line);
            } catch (NumberFormatException ex) {
                System.out.print("Invalid input. Please enter a number: ");
            }
        }
    }

    private void printReceipt(String movieName, int[] seatNumbers, int numberOfTickets, double totalAmount) {
        System.out.println("\n========= BOOKING RECEIPT =========");
        System.out.println("Movie Name      : " + movieName);
        System.out.print("Seat Number(s) : ");
        for (int i = 0; i < seatNumbers.length; i++) {
            System.out.print(seatNumbers[i]);
            if (i < seatNumbers.length - 1) System.out.print(", ");
        }
        System.out.println();
        System.out.println("Number of Tickets: " + numberOfTickets);
        System.out.printf("Total Amount    : $%.2f\n", totalAmount);
        System.out.println("====================================\n");
    }
}

