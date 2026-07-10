package pt.ipp.isep.dei.esinf.domain;

import pt.ipp.isep.dei.esinf.struct.tree.TripAVL;
import pt.ipp.isep.dei.esinf.struct.tree.VehicleAVL;

import java.util.*;

public class Exercicio4 {
    public Map<Integer, Map<Integer, Double>> findMaxDistanceTripsForVehicles(Set<Integer> vehicleIds, VehicleAVL vehicles, TripAVL trips) {
        Map<Integer, Map<Integer, Double>> maxDistanceTrips = new HashMap<>();

        for (int vehicleId : vehicleIds) {
            Map<Integer, Double> innerMap = new HashMap<>();
            Optional<Vehicle> vehicle = vehicles.findVehicleById(vehicleId);

            if (vehicle.isPresent()) {
                Set<Trip> tripsWithVehicle = trips.findAllTripsWithVehicle(vehicleId);
                MaxDistanceTrip maxDistanceTrip = findMaxDistanceTrip(tripsWithVehicle);
                innerMap.put(maxDistanceTrip.getTrip().getId(), maxDistanceTrip.getDistance());
                maxDistanceTrips.put(vehicleId, innerMap);
            }
        }

        return maxDistanceTrips;
    }

    public MaxDistanceTrip findMaxDistanceTrip(Set<Trip> trips) {
        double distance;
        double temp = 0;
        MaxDistanceTrip maxDistanceTrip = new MaxDistanceTrip();
        Exercicio3 exercicio3 = new Exercicio3();

        for (Trip trip : trips) {
            Coordinates coordsOrigem = exercicio3.findInitialCoordinates(trip);
            Coordinates coordsDestino = exercicio3.findFinalCoordinates(trip);

            distance = calculateDistance(coordsOrigem.getLatitude(), coordsOrigem.getLongitude(), coordsDestino.getLatitude(), coordsDestino.getLongitude());

            if (distance > temp || temp == 0) {
                maxDistanceTrip = new MaxDistanceTrip(trip, distance);
            }
            temp = distance;

        }

        return maxDistanceTrip;
    }

    public static double calculateDistance(double latitudeOrigem, double longitudeOrigem, double latitudeDestino, double longitudeDestino) {
        double dx = latitudeDestino - latitudeOrigem;
        double dy = longitudeDestino - longitudeOrigem;
        return Math.sqrt(dx * dx + dy * dy);
    }
}
