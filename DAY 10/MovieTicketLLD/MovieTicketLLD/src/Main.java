import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashSet;
import java.util.List;
import java.util.Set;

// Represents a customer who wants to book movie tickets.
class Customer {
    private final int customerId;
    private final String customerName;

    Customer(int customerId, String customerName) {
        this.customerId = customerId;
        this.customerName = customerName;
    }

    String getCustomerName() {
        return customerName;
    }
}

// Stores basic information about a movie.
class Film {
    private final int filmId;
    private final String title;
    private final String genre;

    Film(int filmId, String title, String genre) {
        this.filmId = filmId;
        this.title = title;
        this.genre = genre;
    }

    String getTitle() {
        return title;
    }
}

// A seat belongs to a screen. Its booking status is maintained per show.
class Seat {
    private final int seatId;
    private final String seatCode;

    Seat(int seatId, String seatCode) {
        this.seatId = seatId;
        this.seatCode = seatCode;
    }

    int getSeatId() {
        return seatId;
    }

    String getSeatCode() {
        return seatCode;
    }
}

// A cinema screen contains seats.
class Screen {
    private final int screenId;
    private final String screenName;
    private final List<Seat> seats = new ArrayList<>();

    Screen(int screenId, String screenName) {
        this.screenId = screenId;
        this.screenName = screenName;
    }

    void addSeat(Seat seat) {
        seats.add(seat);
    }

    List<Seat> getSeats() {
        return seats;
    }

    String getScreenName() {
        return screenName;
    }
}

// Each show has its own seat availability.
class MovieShow {
    private final int showId;
    private final Film film;
    private final Screen screen;
    private final String startTime;
    private final Set<Integer> reservedSeatIds = new HashSet<>();

    MovieShow(int showId, Film film, Screen screen, String startTime) {
        this.showId = showId;
        this.film = film;
        this.screen = screen;
        this.startTime = startTime;
    }

    Film getFilm() {
        return film;
    }

    Screen getScreen() {
        return screen;
    }

    String getStartTime() {
        return startTime;
    }

    boolean isSeatAvailable(int seatId) {
        return reservedSeatIds.contains(seatId) == false
                && screen.getSeats().stream().anyMatch(s -> s.getSeatId() == seatId);
    }

    void reserveSeats(List<Seat> seatsToReserve) {
        for (Seat seat : seatsToReserve) {
            reservedSeatIds.add(seat.getSeatId());
        }
    }
}

// Handles payment. This is a simple simulation, not a real payment gateway.
class PaymentService {
    boolean pay(double total) {
        System.out.println("Processing payment: Rs." + total);
        System.out.println("Payment successful.");
        return true;
    }
}

// Stores the final booking details.
class TicketBooking {
    private final int bookingNumber;
    private final Customer customer;
    private final MovieShow movieShow;
    private final List<Seat> seats;
    private final double totalAmount;

    TicketBooking(int bookingNumber, Customer customer, MovieShow movieShow,
                  List<Seat> seats, double totalAmount) {
        this.bookingNumber = bookingNumber;
        this.customer = customer;
        this.movieShow = movieShow;
        this.seats = new ArrayList<>(seats);
        this.totalAmount = totalAmount;
    }

    void printTicket() {
        System.out.println("\n========== MOVIE TICKET ==========");
        System.out.println("Booking Number : " + bookingNumber);
        System.out.println("Customer       : " + customer.getCustomerName());
        System.out.println("Movie          : " + movieShow.getFilm().getTitle());
        System.out.println("Screen         : " + movieShow.getScreen().getScreenName());
        System.out.println("Show Time      : " + movieShow.getStartTime());
        System.out.print("Seats          : ");
        for (int i = 0; i < seats.size(); i++) {
            System.out.print(seats.get(i).getSeatCode());
            if (i < seats.size() - 1) System.out.print(", ");
        }
        System.out.println("\nTotal Amount   : Rs." + totalAmount);
        System.out.println("==================================");
    }
}

// Main service that checks availability and coordinates booking + payment.
class TicketBookingService {
    private static final double PRICE_PER_SEAT = 180.0;
    private int nextBookingNumber = 501;
    private final PaymentService paymentService = new PaymentService();

    TicketBooking book(Customer customer, MovieShow show, List<Integer> requestedSeatIds) {
        if (requestedSeatIds == null || requestedSeatIds.isEmpty()) {
            System.out.println("Please select at least one seat.");
            return null;
        }

        // Prevent the same seat ID from being entered twice in one request.
        Set<Integer> uniqueIds = new HashSet<>(requestedSeatIds);
        if (uniqueIds.size() != requestedSeatIds.size()) {
            System.out.println("Duplicate seat selection is not allowed.");
            return null;
        }

        List<Seat> chosenSeats = new ArrayList<>();

        for (int seatId : requestedSeatIds) {
            if (!show.isSeatAvailable(seatId)) {
                System.out.println("Seat ID " + seatId + " is invalid or already booked.");
                return null;
            }

            for (Seat seat : show.getScreen().getSeats()) {
                if (seat.getSeatId() == seatId) {
                    chosenSeats.add(seat);
                    break;
                }
            }
        }

        double amount = chosenSeats.size() * PRICE_PER_SEAT;

        // Reserve seats only after successful payment.
        if (paymentService.pay(amount)) {
            show.reserveSeats(chosenSeats);
            TicketBooking booking = new TicketBooking(
                    nextBookingNumber++, customer, show, chosenSeats, amount);
            System.out.println("Booking completed successfully!");
            return booking;
        }

        System.out.println("Booking failed because payment was unsuccessful.");
        return null;
    }
}

public class Main {
    public static void main(String[] args) {
        Customer customer = new Customer(10, "Ananya");

        Film film = new Film(201, "Interstellar", "Sci-Fi");

        Screen screen = new Screen(1, "Screen 2");
        screen.addSeat(new Seat(1, "B1"));
        screen.addSeat(new Seat(2, "B2"));
        screen.addSeat(new Seat(3, "B3"));
        screen.addSeat(new Seat(4, "B4"));

        MovieShow eveningShow = new MovieShow(301, film, screen, "7:15 PM");

        TicketBookingService bookingService = new TicketBookingService();

        List<Integer> selectedSeats = Arrays.asList(1, 3);
        TicketBooking ticket = bookingService.book(customer, eveningShow, selectedSeats);

        if (ticket != null) {
            ticket.printTicket();
        }

        // Try booking an already reserved seat to demonstrate validation.
        System.out.println("\nTrying to book B1 again:");
        bookingService.book(customer, eveningShow, Arrays.asList(1));
    }
}
