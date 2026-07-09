# Movie Ticket Booking System (Core Java)

A console-based, menu-driven **Movie Ticket Booking System** built using **Core Java only** (no GUI, no database, no external libraries).

## Features
- Displays **5+ movies** with ticket prices
- **30 seats per movie**
- Book **one or multiple seats**
- Prevents **double booking** of seats
- Automatically calculates **total amount**
- Prints a **booking receipt** with:
  - Movie Name
  - Seat Number(s)
  - Number of Tickets
  - Total Amount
- Cancel booked tickets
- Shows **updated seat availability** after booking/cancellation
- Clean and modular **OOP design**:
  - `Main.java`
  - `Movie.java`
  - `BookingSystem.java`

## Project Structure
```
MovieTicketBooking/
  src/
    Main.java
    Movie.java
    BookingSystem.java
  README.md
  .gitignore
```

## How to Run (VS Code / Terminal)

### Compile
From the project folder:
```bash
javac src/*.java
```

### Run
```bash
java -cp src Main
```

## Sample Input / Output

### Example Flow: Booking
**Input (user):**
- Menu: `1`
- Select movie: `2` (The Dark Knight)
- Seats to book: `3`
- Seat numbers: `1 5 7`

**Output (system excerpt):**
```
========= BOOKING RECEIPT =========
Movie Name      : The Dark Knight
Seat Number(s) : 1, 5, 7
Number of Tickets: 3
Total Amount    : $45.00
====================================
Updated availability: Available seats: 2 3 4 6 8 ...
```

### Example Flow: Cancellation
- Menu: `2`
- Select movie: `2` (The Dark Knight)
- Seats to cancel: `2`
- Seat numbers: `1 7`

**Output (system excerpt):**
```
Cancellation successful.
Canceled 2 ticket(s). Amount refunded: $30.00
Updated availability: Available seats: 1 2 3 4 6 7 8 ...
```

## Notes
- Seats are stored in memory only (no database), so availability resets every time you run the program.

## Author
Built for GitHub portfolio using Core Java.

