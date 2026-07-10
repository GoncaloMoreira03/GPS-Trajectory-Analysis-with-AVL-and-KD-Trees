package pt.ipp.isep.dei.esinf.domain;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;

import java.util.Objects;
import java.util.TreeSet;

@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Trip implements Comparable<Trip> {
    private String dayNum;
    @EqualsAndHashCode.Include
    private int vehicleId;


    @EqualsAndHashCode.Include
    private int id;

    public Trip(String dayNum, int vehicleId, int id) {
        this.dayNum = dayNum;
        this.vehicleId = vehicleId;
        this.id = id;
    }

    public Trip(int vehicleId, int id) {
        this.vehicleId = vehicleId;
        this.id = id;
    }

    public Trip() {

    }


    public Trip(int id) {
        this.id = id;
    }

    private TreeSet<TripEntry> entries = new TreeSet<>();

    @Override
    public int compareTo(Trip o){
        int tripC = id-o.id;
        int vehicleC = vehicleId-o.vehicleId;
        if(tripC!=0){
            return tripC;
        }
        return vehicleC;
    }

    public boolean addEntry(TripEntry entry) {
        return entries.add(entry);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Trip trip = (Trip) o;
        return dayNum == trip.dayNum && vehicleId == trip.vehicleId && id == trip.id;
    }

    @Override
    public int hashCode() {
        return Objects.hash(dayNum,vehicleId,id);
    }

    public double getLength(){
        TripEntry origin=Exercicio3.findEntryWithEarliestTimestamp(entries);
        TripEntry destination= Exercicio3.findEntryWithLatestTimestamp(entries);
        return Exercicio4.calculateDistance(origin.getCoordinates().getLatitude(), origin.getCoordinates().getLongitude(), destination.getCoordinates().getLatitude(), destination.getCoordinates().getLongitude());
    }
    @Override
    public String toString() {
        return "Tripid=" + id + " vehicleID=" +vehicleId+
                "  distance='" + getLength() + '\'' +
                '}';
    }



}
