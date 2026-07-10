package pt.ipp.isep.dei.esinf.domain;

import java.util.Objects;

public class MaxDistanceTrip {
    private Trip trip;
    private double distance;

    public MaxDistanceTrip(Trip trip, double distance) {
        setTrip(trip);
        setDistance(distance);
    }

    public MaxDistanceTrip(){}

    public Trip getTrip() {
        return trip;
    }

    public void setTrip(Trip trip) {
        this.trip = trip;
    }

    public double getDistance() {
        return distance;
    }

    public void setDistance(double distance) {
        this.distance = distance;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        MaxDistanceTrip maxDistanceTrip = (MaxDistanceTrip) o;
        return trip == maxDistanceTrip.trip && Double.compare(maxDistanceTrip.distance, distance) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(trip, distance);
    }

    @Override
    public String toString() {
        return "MaxDistanceTrip{" +
                "trip=" + trip +
                ", distance=" + distance +
                '}';
    }
}
