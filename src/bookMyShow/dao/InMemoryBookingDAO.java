package bookMyShow.dao;

import bookMyShow.models.Seat;

import java.util.List;
import java.util.Map;
import java.util.concurrent.ConcurrentHashMap;

public class InMemoryBookingDAO implements BookingDao{

    private Map<String, Map<String, Seat>> showInventory = new ConcurrentHashMap<>();

    public List<String> getSeatsForShow(String showId) {
        return showInventory.getOrDefault(showId, Map.of()).values().stream()
                .map(Seat::getId)
                .toList();
    }

    public void addSeatsToShow(String showId, List<Seat> seats) {
        Map<String, Seat> seatMap = new ConcurrentHashMap<>();
        for (Seat seat : seats) {
            seatMap.put(seat.getId(), seat);
        }
        showInventory.put(showId, seatMap);
    }

    public Seat getSeat(String showId, String seatId) {
        return showInventory.getOrDefault(showId, Map.of()).get(seatId);
    }

}
