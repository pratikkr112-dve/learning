package bookMyShow;

import bookMyShow.dao.BookingDao;
import bookMyShow.dao.InMemoryBookingDAO;
import bookMyShow.models.Seat;
import bookMyShow.services.BookingService;
import bookMyShow.services.BookingServiceImpl;

import java.util.List;

public class Main {

        public static void main(String[] args) {
            BookingDao dao = new InMemoryBookingDAO();
            BookingService bookingService = new BookingServiceImpl(dao);
            String showId = "MOVIE_AVENGERS_001";
            List<Seat> hallSeats = List.of(
                    new Seat("A1"), new Seat("A2"), new Seat("A3"),
                    new Seat("B1"), new Seat("B2")
            );
            dao.addSeatsToShow(showId, hallSeats);

            System.out.println("--- Welcome to BookMyShow ---");

            List<String> aliceSeats = List.of("A1", "A2");
            boolean aliceSelection = bookingService.selectSeats(showId, aliceSeats, "Alice_User");

            if (aliceSelection) {
                System.out.println("SUCCESS: Alice has locked seats: " + aliceSeats);

                List<String> bobSeats = List.of("A2", "A3");
                boolean bobSelection = bookingService.selectSeats(showId, bobSeats, "Bob_User");

                if (!bobSelection) {
                    System.out.println("FAILURE: Bob could not lock " + bobSeats + " (Seat A2 is locked by Alice)");
                }
                bookingService.bookSeat(showId, aliceSeats);
                System.out.println("CONFIRMED: Alice successfully booked " + aliceSeats);
            }

            Seat seatA1 = dao.getSeat(showId, "A1");
            System.out.println("Seat A1 Final Status: " + seatA1.getStatus());
        }
    }
