import java.util.Arrays;

/**
 * Represents a single movie in the ticket booking system.
 * Each movie has its own seat availability.
 */
public class Movie {
    private final String name;
    private final double pricePerTicket;

    // true -> seat is booked
    private final boolean[] bookedSeats;

    /**
     * Creates a movie with a given seat count.
     *
     * @param name Movie name
     * @param pricePerTicket price per ticket
     * @param seatCount total number of seats
     */
    public Movie(String name, double pricePerTicket, int seatCount) {
        this.name = name;
        this.pricePerTicket = pricePerTicket;
        this.bookedSeats = new boolean[seatCount];
    }

    public String getName() {
        return name;
    }

    public double getPricePerTicket() {
        return pricePerTicket;
    }

    public int getSeatCount() {
        return bookedSeats.length;
    }

    /**
     * Checks whether a seat number is valid.
     * Seat numbers are 1-based for the user.
     */
    public boolean isValidSeatNumber(int seatNumber) {
        return seatNumber >= 1 && seatNumber <= bookedSeats.length;
    }

    /**
     * Returns true if the given seat number is already booked.
     */
    public boolean isSeatBooked(int seatNumber) {
        if (!isValidSeatNumber(seatNumber)) {
            return false;
        }
        return bookedSeats[seatNumber - 1];
    }

    /**
     * Attempts to book a list of seats.
     *
     * @param seatNumbers 1-based seat numbers
     * @return true if all seats were available and are booked successfully
     */
    public boolean bookSeats(int[] seatNumbers) {
        // First pass: validate availability
        for (int seat : seatNumbers) {
            if (!isValidSeatNumber(seat) || isSeatBooked(seat)) {
                return false;
            }
        }

        // Second pass: book them
        for (int seat : seatNumbers) {
            bookedSeats[seat - 1] = true;
        }
        return true;
    }

    /**
     * Cancels (unbooks) seats.
     *
     * @param seatNumbers 1-based seat numbers
     * @return true if all listed seats were booked and are now canceled successfully
     */
    public boolean cancelSeats(int[] seatNumbers) {
        // First pass: validate booked state
        for (int seat : seatNumbers) {
            if (!isValidSeatNumber(seat) || !isSeatBooked(seat)) {
                return false;
            }
        }

        // Second pass: cancel them
        for (int seat : seatNumbers) {
            bookedSeats[seat - 1] = false;
        }
        return true;
    }

    /**
     * Calculates total amount for a list of seat numbers.
     */
    public double calculateTotal(int[] seatNumbers) {
        return seatNumbers.length * pricePerTicket;
    }

    /**
     * Returns seat availability string for display.
     * Example: "Available seats: 1 2 5 6 ..."
     */
    public String getAvailabilitySummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("Available seats: ");

        boolean anyAvailable = false;
        for (int i = 0; i < bookedSeats.length; i++) {
            if (!bookedSeats[i]) {
                anyAvailable = true;
                sb.append(i + 1).append(' ');
            }
        }

        if (!anyAvailable) {
            sb.append("None");
        }

        return sb.toString().trim();
    }

    /**
     * Prints seats in a compact format for easier reading.
     */
    public String getBookedSeatsSummary() {
        StringBuilder sb = new StringBuilder();
        sb.append("Booked seats: ");

        boolean anyBooked = false;
        for (int i = 0; i < bookedSeats.length; i++) {
            if (bookedSeats[i]) {
                anyBooked = true;
                sb.append(i + 1).append(' ');
            }
        }

        if (!anyBooked) {
            sb.append("None");
        }

        return sb.toString().trim();
    }

    @Override
    public String toString() {
        return String.format("%s - $%.2f", name, pricePerTicket);
    }

    /**
     * For debugging/testing (not required by main flow).
     */
    @SuppressWarnings("unused")
    private String seatsAsString() {
        return Arrays.toString(bookedSeats);
    }
}

