package pt.ipp.isep.dei.esinf.domain;

import pt.ipp.isep.dei.esinf.struct.tree.KDTree;
import pt.ipp.isep.dei.esinf.struct.tree.TripAVL;

public  class Exercicio5 {


    //O(logn)
    public static   Trip findClosestTripEntryToCoords(Coordinates origin, Coordinates destination, KDTree<Trip> originTree, KDTree<Trip> destinationTree) {
        double originLongitude=origin.getLongitude();
        double originLatitude=origin.getLatitude();
        double destinationLongitude=destination.getLongitude();
        double destinationLatitude=destination.getLatitude();

        Trip nearestOriginTrip = originTree.findNearestNeighbour(originTree.getRoot(), originLongitude, originLatitude, null, true);
        Trip nearestDestinationTrip = destinationTree.findNearestNeighbour(destinationTree.getRoot(), destinationLongitude, destinationLatitude, null, true);

        if (nearestOriginTrip == null || nearestDestinationTrip == null) {
            return null;
        }

        if(nearestOriginTrip.equals(nearestDestinationTrip)) {
            return nearestOriginTrip;
        }else{

            TripEntry closestOriginX = Exercicio3.findEntryWithEarliestTimestamp(nearestOriginTrip.getEntries());
            TripEntry closestOriginY= Exercicio3.findEntryWithLatestTimestamp(nearestOriginTrip.getEntries());

            TripEntry closestDestinationX = Exercicio3.findEntryWithEarliestTimestamp(nearestDestinationTrip.getEntries());
            TripEntry closestDestinationY= Exercicio3.findEntryWithLatestTimestamp(nearestDestinationTrip.getEntries());

            double distanceForOrigin = closestOriginX != null ? calculateDistanceBetweenOriginsAndDestinations(closestOriginX.getCoordinates().getLongitude(), closestOriginX.getCoordinates().getLatitude(),
                    closestOriginY.getCoordinates().getLongitude(), closestOriginY.getCoordinates().getLatitude(), originLongitude,originLatitude,destinationLongitude, destinationLatitude) : Double.POSITIVE_INFINITY;
            double distanceForDestination = closestDestinationX != null ? calculateDistanceBetweenOriginsAndDestinations(closestDestinationX.getCoordinates().getLongitude(), closestDestinationX.getCoordinates().getLatitude(),
                    closestDestinationY.getCoordinates().getLongitude(), closestDestinationY.getCoordinates().getLatitude(), originLongitude,originLatitude,destinationLongitude, destinationLatitude) : Double.POSITIVE_INFINITY;

            if(distanceForOrigin==distanceForDestination) {
                if(nearestOriginTrip.compareTo(nearestDestinationTrip)<=0){
                    return nearestOriginTrip;
                }else {
                    return nearestDestinationTrip;
                }
            }

            return (distanceForOrigin < distanceForDestination) ? nearestOriginTrip : nearestDestinationTrip;
        }

    }
    public static double calculateDistanceBetweenOriginsAndDestinations(
            double origin1Longitude, double origin1Latitude,
            double origin2Longitude, double origin2Latitude,
            double destination1Longitude, double destination1Latitude,
            double destination2Longitude, double destination2Latitude) {

        double distanceBetweenOrigins =Exercicio4.calculateDistance(
                origin1Longitude, origin1Latitude,
                origin2Longitude, origin2Latitude);

        double distanceBetweenDestinations = Exercicio4.calculateDistance(
                destination1Longitude, destination1Latitude,
                destination2Longitude, destination2Latitude);

        return distanceBetweenOrigins + distanceBetweenDestinations;
    }



}

