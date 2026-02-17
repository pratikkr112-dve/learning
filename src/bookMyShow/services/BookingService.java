package bookMyShow.services;

import bookMyShow.models.Seat;

import java.util.List;

public interface BookingService {

    List<Seat> bookSeat(String showId, List<String> seatIds);

    boolean selectSeats(String showId, List<String> seatIds, String userId);
}
