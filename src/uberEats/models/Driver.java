package uberEats.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
@Builder
public class Driver {

    private String id;

    private String name;

    private String phoneNumber;

    private boolean isAvailable;

    private double currentLat;

    private double currentLng;

    private String stationCode; // The station code this driver is associated with

    private double rating;
}
