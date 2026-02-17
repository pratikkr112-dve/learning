package uberEats.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.apache.commons.math3.analysis.function.Add;

@AllArgsConstructor
@Builder
@NoArgsConstructor
@Data
public class Restaraunt {

    private String restaurantId;

    private String name;

    private String description;

    private String phoneNumber;

    private String email;

    private Address address;

    private String stationCode; // The station code this restaurant delivers to
}
