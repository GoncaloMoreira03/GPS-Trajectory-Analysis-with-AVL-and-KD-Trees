package org.example;

import com.sun.source.tree.Tree;
import pt.ipp.isep.dei.esinf.domain.*;
import pt.ipp.isep.dei.esinf.io.FileImporter;
import pt.ipp.isep.dei.esinf.struct.Trees;
import pt.ipp.isep.dei.esinf.struct.tree.KDTree;
import pt.ipp.isep.dei.esinf.struct.tree.TripAVL;

import static org.junit.jupiter.api.Assertions.*;

class Exercicio5Test {

    private  Exercicio5 exercicio5;
    private TripAVL tripAVL;
    private Trees trees;
    private KDTree<Trip> origins;
    private KDTree<Trip> destinations;
    private FileImporter importer;

    @org.junit.jupiter.api.Test
    void findClosestTripEntryToCoords() {
        exercicio5=new Exercicio5();
         tripAVL= new TripAVL();
         trees= new Trees(tripAVL);

        Trip trip1 = new Trip("trip1", 1, 1);
        trip1.addEntry(new TripEntry(new Coordinates(0, 43.1, -83.9))); // Origin
        trip1.addEntry(new TripEntry(new Coordinates(1000, 43.2, -83.1))); // Destination
        tripAVL.insert(trip1);

        Trip trip2 = new Trip("trip2", 2, 2);
        trip2.addEntry(new TripEntry(new Coordinates(0, 50, -80))); // Origin
        trip2.addEntry(new TripEntry(new Coordinates(2000, 50.1, -80.1))); // Destination
        tripAVL.insert(trip2);

        Trip trip3 = new Trip("trip3", 3, 3);
        trip3.addEntry(new TripEntry(new Coordinates(0, 43, -84))); // Origin
        trip3.addEntry(new TripEntry(new Coordinates(3000, 43.11, -83))); // Destination
        tripAVL.insert(trip3);

        Trip trip4 = new Trip("trip4", 4, 4);
        trip4.addEntry(new TripEntry(new Coordinates(0, 42, -85))); // Origin
        trip4.addEntry(new TripEntry(new Coordinates(4000, 43.5, -82))); // Destination
        tripAVL.insert(trip4);

        Trip trip5 = new Trip("trip5", 5, 5);
        trip5.addEntry(new TripEntry(new Coordinates(0, 44, -86))); // Origin
        trip5.addEntry(new TripEntry(new Coordinates(5000, 44.5, -81))); // Destination
        tripAVL.insert(trip5);

        origins= trees.getOriginTree();
        destinations= trees.getDestinationTree();
        Coordinates origin=new Coordinates(0, 43, -84);
        Coordinates destination= new Coordinates(1,43.1, -83);

        Trip result = Exercicio5.findClosestTripEntryToCoords(origin, destination, origins, destinations);

        assertEquals(trip3, result);

    }

    @org.junit.jupiter.api.Test

    void differentOriginandDestTrip() {
        TripAVL tripAVL= new TripAVL();
        trees= new Trees(tripAVL);


        Trip trip1 = new Trip("trip1", 1, 1);
        trip1.addEntry(new TripEntry(new Coordinates(0, 2, 2)));
        trip1.addEntry(new TripEntry(new Coordinates(1000, 2, 3)));
        tripAVL.insert(trip1);

        Trip trip2 = new Trip("trip2", 2, 2);
        trip2.addEntry(new TripEntry(new Coordinates(0,4 , 4)));
        trip2.addEntry(new TripEntry(new Coordinates(2000, 100, 100)));
        tripAVL.insert(trip2);


        origins=trees.getOriginTree();
        destinations= trees.getDestinationTree();

        Coordinates origin=new Coordinates(0, 4, 4);
        Coordinates destination= new Coordinates(1,2, 3);

        Trip result = Exercicio5.findClosestTripEntryToCoords(origin, destination, origins, destinations);
        double trip1Distance= Exercicio5.calculateDistanceBetweenOriginsAndDestinations(2, 2,4,4, 3, 2,3, 2);
        double trip2Distance= Exercicio5.calculateDistanceBetweenOriginsAndDestinations(4,4,4, 4, 100,100, 3, 2);
        assertTrue(trip1Distance<trip2Distance);
        System.out.println(trip1Distance);
        System.out.println(trip2Distance);

        assertEquals(trip1, result);
    }

     @org.junit.jupiter.api.Test

    void testTieBreakers() {
        TripAVL tripAVL = new TripAVL();
        trees = new Trees(tripAVL);


        Trip Trip1 = new Trip("1", 100, 101);
        Trip1.addEntry(new TripEntry(new Coordinates(0, 2, 2)));
        Trip1.addEntry(new TripEntry(new Coordinates(100, 4, 4)));
        tripAVL.insert(Trip1);

        Trip Trip2 = new Trip("2", 1, 1);
        Trip2.addEntry(new TripEntry(new Coordinates(0, 1, 1)));
        Trip2.addEntry(new TripEntry(new Coordinates(200, 150, 150)));
        tripAVL.insert(Trip2);

        Trip Trip3 = new Trip("3", 101, 100);
        Trip3.addEntry(new TripEntry(new Coordinates(100, 1, 1)));
        Trip3.addEntry(new TripEntry(new Coordinates(0, 3, 3)));
        tripAVL.insert(Trip3);

        Trip expectedTrip = new Trip("4", 100, 100);
        expectedTrip.addEntry(new TripEntry(new Coordinates(0, 1, 1)));
        expectedTrip.addEntry(new TripEntry(new Coordinates(100, 3, 3)));
        tripAVL.insert(expectedTrip);

        origins = trees.getOriginTree();
        destinations = trees.getDestinationTree();

        Coordinates origin = new Coordinates(0, 2, 2);
        Coordinates destination = new Coordinates(1, 3, 3);

        Trip result = Exercicio5.findClosestTripEntryToCoords(origin, destination, origins, destinations);


        assertEquals(expectedTrip, result);
    }

    @org.junit.jupiter.api.Test

    void biggerSample(){
        importer = new FileImporter();
        trees = importer.importTrees();
        tripAVL = trees.getTrips();
        origins=trees.getOriginTree();
        destinations=trees.getDestinationTree();
        Coordinates origin = new Coordinates(0, 42.2677, -83.77121);
        Coordinates destination = new Coordinates(1, 42.23099,-83.68012167 );
        Trip result = Exercicio5.findClosestTripEntryToCoords(origin, destination, origins, destinations);
        assertEquals(567, result.getId());



    }



}