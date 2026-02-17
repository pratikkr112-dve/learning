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
public class Station {
    private String code;
    private String name;
    private LocalDateTime arrival;
    private int haltMinutes;
    private int platformNumber;


    public long getBufferTimeInMinutes() {
        return java.time.Duration.between(LocalDateTime.now(), arrival).toMinutes();
    }
}
