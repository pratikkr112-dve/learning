package bookMyShow.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import java.util.concurrent.locks.ReentrantLock;

@AllArgsConstructor
@NoArgsConstructor
@Data
@Builder
public class Seat {

    private String id;

    private SeatStatus status;

    private ReentrantLock reentrantLock;

    private Long occupiedAt;

    private boolean isLocked;

    public Seat(String id) {
        this.id = id;
        this.status = SeatStatus.AVAILABLE;
        this.reentrantLock = new ReentrantLock();
        this.occupiedAt = null;
        this.isLocked = false;
    }
}
