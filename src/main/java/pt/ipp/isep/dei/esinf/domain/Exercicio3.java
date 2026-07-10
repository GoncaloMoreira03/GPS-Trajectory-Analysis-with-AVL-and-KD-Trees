package pt.ipp.isep.dei.esinf.domain;

import pt.ipp.isep.dei.esinf.struct.tree.TripAVL;

import java.util.*;

public class Exercicio3 {
    public static List<Coordinates> getInitialCoordinates(TripAVL trips) {
        List<Coordinates> initialCoordinatesList = new ArrayList<>();

        for (Trip trip : trips.inOrder()) {
            Coordinates initialCoordinates = findInitialCoordinates(trip);
            if (initialCoordinates != null) {
                initialCoordinatesList.add(initialCoordinates);
            }
        }

        return initialCoordinatesList;
    }

    public static List<Coordinates> getFinalCoordinates(TripAVL trips) {
        List<Coordinates> finalCoordinatesList = new ArrayList<>();

        for (Trip trip : trips.inOrder()) {
            Coordinates finalCoordinates = findFinalCoordinates(trip);
            if (finalCoordinates != null) {
                finalCoordinatesList.add(finalCoordinates);
            }
        }

        return finalCoordinatesList;
    }

    public static Coordinates findInitialCoordinates(Trip trip) {
        if (trip.getEntries().isEmpty()) {
            return null;
        }
        TripEntry initialEntry = findEntryWithEarliestTimestamp(trip.getEntries());
        Coordinates initialPoint = initialEntry.getCoordinates();
        return new Coordinates(initialPoint.getTimeStamp(), initialPoint.getLatitude(), initialPoint.getLongitude());
    }

    public static Coordinates findFinalCoordinates(Trip trip) {
        if (trip.getEntries().isEmpty()) {
            return null;
        }
        TripEntry finalEntry = findEntryWithLatestTimestamp(trip.getEntries());
        Coordinates finalPoint = finalEntry.getCoordinates();
        return new Coordinates(finalPoint.getTimeStamp(), finalPoint.getLatitude(), finalPoint.getLongitude());
    }

    public static TripEntry findEntryWithEarliestTimestamp(TreeSet<TripEntry> entries) {
        TripEntry earliestEntry = null;
        for (TripEntry entry : entries) {
            if (earliestEntry == null || entry.getCoordinates().getTimeStamp() < earliestEntry.getCoordinates().getTimeStamp()) {
                earliestEntry = entry;
            }
        }
        return earliestEntry;
    }

    public static TripEntry findEntryWithLatestTimestamp(TreeSet<TripEntry> entries) {
        TripEntry latestEntry = null;
        for (TripEntry entry : entries) {
            if (latestEntry == null || entry.getCoordinates().getTimeStamp() > latestEntry.getCoordinates().getTimeStamp()) {
                latestEntry = entry;
            }
        }
        return latestEntry;
    }
}
