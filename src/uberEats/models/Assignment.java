package uberEats.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Assignment {
    private String id;
    private String orderId;
    private String driverId;
    private LocalDateTime assignedAt;
    private String status;
}
