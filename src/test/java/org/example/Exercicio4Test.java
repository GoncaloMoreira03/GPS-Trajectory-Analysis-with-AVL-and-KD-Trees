package org.example;

import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.esinf.domain.*;
import pt.ipp.isep.dei.esinf.io.FileImporter;
import pt.ipp.isep.dei.esinf.struct.Trees;

import java.util.*;

import static org.junit.jupiter.api.Assertions.assertEquals;

class Exercicio4Test {
    Exercicio4 exercicio4 = new Exercicio4();

    @Test
    void findMaxDistanceTripsForVehicles() {
        FileImporter fileImporter = new FileImporter();
        Trees trees = fileImporter.importTrees();
        Set<Integer> vehicles = new HashSet<>();

        vehicles.add(10);
        vehicles.add(11);
        vehicles.add(140);

        Map<Integer, Map<Integer, Double>> result = exercicio4.findMaxDistanceTripsForVehicles(vehicles, trees.getVehicles(), trees.getTripAVLTest());

        Map<Integer, Map<Integer, Double>> expectedResult = new HashMap<>();
        expectedResult.put(10, Map.of(2213, 0.03882480368370202));
        expectedResult.put(11, Map.of(2294, 1.1257725747243425E-4));
        expectedResult.put(140, Map.of(2003, 2.453133320887499E-4));

        assertEquals(expectedResult, result);
    }

    @Test
    public void testCalculateDistance() {
        Exercicio4 exercicio4 = new Exercicio4();

        double x1 = 42.28457278;
        double y1 = -83.74321417;
        double x2 = 42.29250111;
        double y2 = -83.7052075;

        double result = exercicio4.calculateDistance(x1, y1, x2, y2);

        double expectedResult = 0.03882480368370202;

        assertEquals(expectedResult, result);
    }

    @Test
    public void testFindMaxDistanceTrip() {
        Trip trip1 = new Trip(10, 2213);

        trip1.addEntry(new TripEntry(new Coordinates(0, 42.28457278,-83.74321417)));
        trip1.addEntry(new TripEntry(new Coordinates(300,42.28457278,-83.74321417)));
        trip1.addEntry(new TripEntry(new Coordinates(1100,42.28457278,-83.74321417)));
        trip1.addEntry(new TripEntry(new Coordinates(386000,42.29250111,-83.7052075)));

        Set<Trip> tripSet = new HashSet<>();
        tripSet.add(trip1);

        MaxDistanceTrip result = exercicio4.findMaxDistanceTrip(tripSet);

        MaxDistanceTrip expectedResult = new MaxDistanceTrip(trip1, 0.03882480368370202);

        assertEquals(expectedResult, result);
    }
}