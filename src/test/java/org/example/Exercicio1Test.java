package org.example;

import org.junit.jupiter.api.BeforeAll;
import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.esinf.domain.Trip;
import pt.ipp.isep.dei.esinf.domain.Vehicle;
import pt.ipp.isep.dei.esinf.io.FileImporter;
import pt.ipp.isep.dei.esinf.struct.Trees;
import pt.ipp.isep.dei.esinf.struct.tree.TripAVL;
import pt.ipp.isep.dei.esinf.struct.tree.VehicleAVL;

import java.util.Iterator;
import java.util.Optional;
import java.util.Set;

import static org.junit.jupiter.api.Assertions.*;

public class Exercicio1Test {

    private static FileImporter importer;

    private static Trees trees;

    private static TripAVL trips;

    private static VehicleAVL vehicles;

    @BeforeAll
    static void setupAll() {
        importer = new FileImporter();
        trees = importer.importTrees();
        trips = trees.getTrips();
        vehicles = trees.getVehicles();
    }

    @Test
    void testFindTripByIdFullSample() {


        Set<Optional<Trip>> results = trips.findTripById(2294);

        Iterator<Optional<Trip>> iterator = results.iterator();

        Optional<Trip> foundTrip = iterator.next();

        assertTrue(foundTrip.isPresent());
        assertEquals(2294, foundTrip.get().getId());
    }

    @Test
    void testFindTripByExistingIdSmallSample() {

        TripAVL trips2 = new TripAVL();

        trips2.insert(new Trip("155.5329374", 10, 2213));
        trips2.insert(new Trip("155.8144791", 11, 2294));
        trips2.insert(new Trip("155.026471", 140, 2003));
        trips2.insert(new Trip("155.8827683", 156, 1389));

        Set<Optional<Trip>> results = trips2.findTripById(2294);

        Iterator<Optional<Trip>> iterator = results.iterator();

        Optional<Trip> foundTrip = iterator.next();

        assertTrue(foundTrip.isPresent());
        assertEquals(2294, foundTrip.get().getId());
    }

    @Test
    void findVehicleByIdFullSample() {
        Optional<Vehicle> foundVehicle = vehicles.findVehicleById(10);
        Optional<Vehicle> expectedVehicle = Optional.of(new Vehicle(10, "EV", "Car", "ELECTRIC", "NO DATA", "FWD", "3500"));
        assertTrue(foundVehicle.isPresent());
        assertEquals(10, foundVehicle.get().getId());
        assertEquals(foundVehicle, expectedVehicle);
    }

    @Test
    void findVehicleByIdSmallSample() {
        VehicleAVL vehicles2 = new VehicleAVL();

        vehicles2.insert(new Vehicle(10, "EV", "Car", "ELECTRIC", "NO DATA", "FWD", "3500"));
        vehicles2.insert(new Vehicle(11, "PHEV", "Car", "4-GAS/ELECTRIC 2.0L", "CVT", "FWD", "4000"));
        vehicles2.insert(new Vehicle(371, "PHEV", "Car", "4-GAS/ELECTRIC 2.0L", "CVT", "FWD", "4000"));
        vehicles2.insert(new Vehicle(379, "PHEV", "Car", "4-GAS/ELECTRIC 1.4L", "NO DATA", "FWD", "4000"));

        Optional<Vehicle> foundVehicle = vehicles2.findVehicleById(11);

        assertTrue(foundVehicle.isPresent());
        assertEquals(11, foundVehicle.get().getId());
        assertEquals(foundVehicle, Optional.of(new Vehicle(11, "PHEV", "Car", "4-GAS/ELECTRIC 2.0L", "CVT", "FWD", "4000")));

    }


    @Test
    void testFindAllTripsWithVehicleFullSample(){


        Set<Trip> results = trips.findAllTripsWithVehicle(10);

        Iterator<Trip> iterator = results.iterator();

        for (int i = 0; i < results.size(); i++) {
            Trip actual = iterator.next();
            assertEquals(10, actual.getVehicleId());
        }

    }

    @Test
    void testFindAllTripsWithVehicleSmallSample(){
        TripAVL trips2 = new TripAVL();

        trips2.insert(new Trip("155.5329374", 10, 2213));
        trips2.insert(new Trip("155.8144791", 10, 2294));
        trips2.insert(new Trip("155.026471", 10, 2003));
        trips2.insert(new Trip("155.8827683", 10, 1389));

        Set<Trip> results = trips2.findAllTripsWithVehicle(10);

        Iterator<Trip> iterator = results.iterator();

        for (int i = 0; i < results.size(); i++) {
            Trip actual = iterator.next();
            assertEquals(10, actual.getVehicleId());
        }



    }

    @Test
    void findAllVehiclesWithTripFullSample(){
        Set<Optional<Vehicle>> results = trips.findAllVehiclesWithTrip(1316);

        Iterator<Optional<Vehicle>> iterator = results.iterator();

       Set<Integer> expectedIds = Set.of(355, 217, 374);

       assertEquals(expectedIds.size(),results.size(),"Number of results do not match the number of expected results");

        for (Optional<Vehicle> result : results) {
            if (result.isEmpty()){
                fail("Results should produce a valid vehicle not an empty one: "+result);
            }

            assertTrue(expectedIds.contains(result.get().getId()), "Diferent vehicle was produced, expected one of "+expectedIds+ ", but got "+result.get().getId());



        }

    }

    @Test
    void findAllVehiclesWithTripSmallSample() {
        TripAVL trips2 = new TripAVL();

        trips2.insert(new Trip("155.5329374", 10, 2213));
        trips2.insert(new Trip("155.8144791", 11, 2213));
        trips2.insert(new Trip("155.026471", 12, 2003));
        trips2.insert(new Trip("155.8827683", 13, 2003));

        Set<Optional<Vehicle>> results = trips2.findAllVehiclesWithTrip(2213);

        Iterator<Optional<Vehicle>> iterator = results.iterator();

        Set<Integer> expectedIds = Set.of(10, 11);

        assertEquals(expectedIds.size(),results.size(),"Number of results do not match the number of expected results");

        for (Optional<Vehicle> result : results) {
            if (result.isEmpty()){
                fail("Results should produce a valid vehicle not an empty one: "+result);
            }
            assertTrue(expectedIds.contains(result.get().getId()), "Diferent vehicle was produced, expected one of "+expectedIds+ ", but got "+result.get().getId());
        }
    }


}
