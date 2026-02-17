package uberEats.services;

import uberEats.models.Station;

import java.time.LocalDateTime;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class TrainRouteService {

    private Map<String, List<Station>> pnrToRouteMap = new LinkedHashMap<>(); // Mocked data

    List<Station> getRoute(String pnr) {
        LocalDateTime now = LocalDateTime.now();
        return Arrays.asList(
            Station.builder().code("NDLS").name("New Delhi").arrival(now.plusMinutes(20)).haltMinutes(2).build(),
            Station.builder().code("CNB").name("Kanpur").arrival(now.plusMinutes(120)).haltMinutes(10).build(),
            Station.builder().code("BPL").name("Bhopal").arrival(now.plusMinutes(360)).haltMinutes(5).build()
    );
    }
}
