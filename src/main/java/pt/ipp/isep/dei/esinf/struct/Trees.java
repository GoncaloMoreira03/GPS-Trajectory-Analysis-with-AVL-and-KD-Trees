package pt.ipp.isep.dei.esinf.struct;

import lombok.AllArgsConstructor;
import lombok.Getter;
import pt.ipp.isep.dei.esinf.domain.Exercicio3;
import pt.ipp.isep.dei.esinf.domain.Trip;
import pt.ipp.isep.dei.esinf.domain.TripEntry;
import pt.ipp.isep.dei.esinf.struct.tree.KDTree;
import pt.ipp.isep.dei.esinf.struct.tree.TripAVL;
import pt.ipp.isep.dei.esinf.struct.tree.VehicleAVL;

@AllArgsConstructor
@Getter
public class Trees {
    private TripAVL trips;
    private VehicleAVL vehicles;
    private TripAVL tripsExercicio2Test;
    private TripAVL tripAVLTest;
    private TripAVL tripExercicio2Test2;

    public Trees(TripAVL trips) {
        this.trips = trips;
    }

    public TripAVL getTrips() {
        return trips;
    }

    public VehicleAVL getVehicles() {
        return vehicles;
    }

    public TripAVL getTripsExercicio2Test() {return tripsExercicio2Test;}

    public TripAVL getTripExercicio2Test2() {return tripExercicio2Test2;}

    public KDTree<Trip> getOriginTree(){
        KDTree<Trip> originTree = new KDTree<Trip>();

        for (Trip trip : trips.inOrder()){
            TripEntry entry= Exercicio3.findEntryWithEarliestTimestamp(trip.getEntries());
            originTree.insert(trip, entry.getCoordinates().getLongitude(), entry.getCoordinates().getLatitude());
        }
        return originTree;

    }
    public KDTree<Trip> getDestinationTree(){
        KDTree<Trip> destinationTree= new KDTree<Trip>();
        for (Trip trip : trips.inOrder()){
            TripEntry entry= Exercicio3.findEntryWithLatestTimestamp(trip.getEntries());
            destinationTree.insert(trip, entry.getCoordinates().getLongitude(), entry.getCoordinates().getLatitude() );
        }
        return destinationTree;
    }
}


