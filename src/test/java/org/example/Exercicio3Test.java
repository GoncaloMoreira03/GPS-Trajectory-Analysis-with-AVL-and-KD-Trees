package org.example;

import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.esinf.domain.Coordinates;
import pt.ipp.isep.dei.esinf.domain.Exercicio3;
import pt.ipp.isep.dei.esinf.domain.Trip;
import pt.ipp.isep.dei.esinf.domain.TripEntry;
import pt.ipp.isep.dei.esinf.io.FileImporter;
import pt.ipp.isep.dei.esinf.struct.Trees;
import pt.ipp.isep.dei.esinf.struct.tree.TripAVL;

import java.util.*;

import static org.junit.Assert.assertEquals;
import static org.junit.Assert.assertNull;

public class Exercicio3Test {

    @Test
    void testGetInitialCoordinates() {
        FileImporter fileImporter = new FileImporter();
        Trees trees = fileImporter.importTrees();
        TripAVL tripAVL = new TripAVL();
        Trip trip = new Trip(2213);
        Trip trip2 = new Trip(2294);
        Trip trip3 = new Trip(2003);
        tripAVL.insert(trip);
        tripAVL.insert(trip2);
        tripAVL.insert(trip3);

        List<Coordinates> initialCoordinates = Exercicio3.getInitialCoordinates(trees.getTripAVLTest());

        List<Coordinates> expectedInitialCoordinatesList = new ArrayList<>();
        expectedInitialCoordinatesList.add(new Coordinates(14200, 42.26996778, -83.73448833));
        expectedInitialCoordinatesList.add(new Coordinates(0, 42.28457278, -83.74321417));
        expectedInitialCoordinatesList.add(new Coordinates(33000, 42.28773667, -83.71934111));

        assertEquals(expectedInitialCoordinatesList, initialCoordinates);
    }

    @Test
    void testGetFinalCoordinates() {
        FileImporter fileImporter = new FileImporter();
        Trees trees = fileImporter.importTrees();
        TripAVL tripAVL = new TripAVL();
        Trip trip = new Trip(2213);
        Trip trip2 = new Trip(2294);
        Trip trip3 = new Trip(2003);
        tripAVL.insert(trip);
        tripAVL.insert(trip2);
        tripAVL.insert(trip3);

        List<Coordinates> finalCoordinates = Exercicio3.getFinalCoordinates(trees.getTripAVLTest());

        List<Coordinates> expectedFinalCoordinatesList = new ArrayList<>();
        expectedFinalCoordinatesList.add(new Coordinates(16700, 42.27018, -83.73436528));
        expectedFinalCoordinatesList.add(new Coordinates(386000, 42.29250111, -83.7052075));
        expectedFinalCoordinatesList.add(new Coordinates(35200, 42.28762417, -83.71933694));

        assertEquals(expectedFinalCoordinatesList, finalCoordinates);
    }


    @Test
    void testFindInitialCoordinatesWithNoEntries() {
        Trip trip = new Trip(2213);
        Coordinates initialCoordinates = Exercicio3.findInitialCoordinates(trip);
        assertNull(initialCoordinates);
    }

    @Test
    void testFindInitialCoordinatesWithEntries() {
        Trip trip = new Trip(2294);
        trip.addEntry(new TripEntry(new Coordinates(33000,42.28773667,-83.71934111)));
        trip.addEntry(new TripEntry(new Coordinates(34000,42.28762417,-83.71933694)));
        trip.addEntry(new TripEntry(new Coordinates(35200,42.28762417,-83.71933694)));
        Coordinates initialCoordinates = Exercicio3.findInitialCoordinates(trip);
        assertEquals(new Coordinates(33000,42.28773667,-83.71934111), initialCoordinates);
    }

    @Test
    void testFindFinalCoordinatesWithNoEntries() {
        Trip trip = new Trip(2213);
        Coordinates finalCoordinates = Exercicio3.findFinalCoordinates(trip);
        assertNull(finalCoordinates);
    }

    @Test
    void testFindFinalCoordinatesWithEntries() {
        Trip trip = new Trip(2294);
        trip.addEntry(new TripEntry(new Coordinates(33000,42.28773667,-83.71934111)));
        trip.addEntry(new TripEntry(new Coordinates(34000,42.28762417,-83.71933694)));
        trip.addEntry(new TripEntry(new Coordinates(35200,42.28762417,-83.71933694)));
        Coordinates finalCoordinates = Exercicio3.findFinalCoordinates(trip);
        assertEquals(new Coordinates(35200,42.28762417,-83.71933694), finalCoordinates);
    }

    @Test
    void testFindEntryWithEarliestTimestamp() {
        TreeSet<TripEntry> entries = new TreeSet<>();
        TripEntry entry1 = new TripEntry(new Coordinates(35200,42.28762417,-83.71933694));
        TripEntry entry2 = new TripEntry(new Coordinates(33000,42.28773667,-83.71934111));
        TripEntry entry3 = new TripEntry(new Coordinates(34000,42.28762417,-83.71933694));
        entries.add(entry1);
        entries.add(entry2);
        entries.add(entry3);
        TripEntry earliestEntry = Exercicio3.findEntryWithEarliestTimestamp(entries);
        assertEquals(entry2, earliestEntry);
    }

    @Test
    void testFindEntryWithLatestTimestamp() {
        TreeSet<TripEntry> entries = new TreeSet<>();
        TripEntry entry1 = new TripEntry(new Coordinates(35200,42.28762417,-83.71933694));
        TripEntry entry2 = new TripEntry(new Coordinates(33000,42.28773667,-83.71934111));
        TripEntry entry3 = new TripEntry(new Coordinates(34000,42.28762417,-83.71933694));
        entries.add(entry1);
        entries.add(entry2);
        entries.add(entry3);
        TripEntry latestEntry = Exercicio3.findEntryWithLatestTimestamp(entries);
        assertEquals(entry1, latestEntry);
    }
}