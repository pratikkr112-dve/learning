package uberEats.services;

import lombok.AllArgsConstructor;
import uberEats.dao.RestaurantDAO;
import uberEats.models.Restaraunt;
import uberEats.models.Station;

import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@AllArgsConstructor
public class SearchService {

    private final RestaurantDAO restaurantDAO;

    private final TrainRouteService trainRouteService;

    public Map<String, List<Restaraunt>> browseRestaurantsByPNR(String pnr) {
        List<Station> route = trainRouteService.getRoute(pnr);
        List<Station> deliverableStations = route.stream()
                .filter(s -> s.getBufferTimeInMinutes() > 60)
                .toList();

        Map<String, List<Restaraunt>> results = new LinkedHashMap<>();
        for (Station station : deliverableStations) {
            results.put(station.getCode(), restaurantDAO.findByStation(station.getCode()));
        }
        return results;
    }
}
