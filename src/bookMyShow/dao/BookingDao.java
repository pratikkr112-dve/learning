package bookMyShow.dao;

import bookMyShow.models.Seat;

import java.util.List;

public interface BookingDao {

    List<String> getSeatsForShow(String showId);

    void addSeatsToShow(String showId, List<Seat> seats);

    Seat getSeat(String showId, String seatId);
}
