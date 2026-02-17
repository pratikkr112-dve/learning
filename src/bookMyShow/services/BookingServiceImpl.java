package bookMyShow.services;

import bookMyShow.dao.BookingDao;
import bookMyShow.models.Seat;
import bookMyShow.models.SeatStatus;
import lombok.AllArgsConstructor;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

@AllArgsConstructor
public class BookingServiceImpl implements BookingService{

    BookingDao bookingDao;

    public List<Seat> bookSeat(String showId, List<String> seatIds) {
        List<Seat> successfullyBookedSeats = new ArrayList<>();
        seatIds.forEach(seat->{
            Seat s = bookingDao.getSeat(showId, seat);
            if(s.getStatus().equals(SeatStatus.LOCKED)) {
                s.setStatus(SeatStatus.BOOKED);
                s.setOccupiedAt(null);
                successfullyBookedSeats.add(s);
            }
        });
        return successfullyBookedSeats;
    }

    public boolean selectSeats(String showId, List<String> seatIds, String userId) {
        Collections.sort(seatIds);
        List<Seat> seats = new ArrayList<>();
        for (String id : seatIds) {
            Seat seat = bookingDao.getSeat(showId, id);
            if (seat == null) return false;
            seats.add(seat);
        }

        for (Seat seat : seats) {
            if (!seat.getReentrantLock().tryLock()) {
                unlockSeats(seats);
                return false;
            }

            if (seat.getStatus() == SeatStatus.BOOKED ||
                    (seat.getStatus() == SeatStatus.LOCKED &&
                            !seat.getOccupiedAt().equals(System.currentTimeMillis()))) {
                unlockSeats(seats);
                return false;
            }
            seat.setStatus(SeatStatus.LOCKED);
            seat.setOccupiedAt(System.currentTimeMillis());
        }
        return true;
    }

    private void unlockSeats(List<Seat> seats) {
        for (Seat seat : seats) {
            if (seat.getStatus().equals(SeatStatus.LOCKED)) {
                seat.setStatus(SeatStatus.AVAILABLE);
                seat.setOccupiedAt(null);
            }
        }
    }
}
