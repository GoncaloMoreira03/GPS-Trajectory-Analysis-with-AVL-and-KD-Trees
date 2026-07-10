package pt.ipp.isep.dei.esinf.struct.tree;

import pt.ipp.isep.dei.esinf.domain.Trip;
import pt.ipp.isep.dei.esinf.domain.Vehicle;
import pt.ipp.isep.dei.esinf.io.FileImporter;
import pt.ipp.isep.dei.esinf.struct.auxiliary.TripVehicle;
import pt.ipp.isep.dei.esinf.struct.auxiliary.VehicleTrips;

import java.util.*;

public class TripAVL extends AVL<Trip> {




    public Set<Trip> findAllTripsWithVehicle(int vehicleId) {
        Set<Trip> result = new HashSet<>();
        findAllTripsWithVehicle(vehicleId, result, root());
        return result;
    }


    private void findAllTripsWithVehicle(int id, Set<Trip> result, Node<Trip> node) {
        if (node == null) {
            return;
        }

        if (node.getElement().getVehicleId() == id) {
            result.add(node.getElement());
        }
        findAllTripsWithVehicle(id, result, node.getLeft());
        findAllTripsWithVehicle(id, result, node.getRight());
    }

    public Set<Optional<Vehicle>> findAllVehiclesWithTrip(int tripId){
        FileImporter importer = new FileImporter();
        VehicleAVL vehicles = importer.importTrees().getVehicles();
        Set<Optional<Vehicle>> result = new HashSet<>();
        findAllVehiclesWithTrip(tripId, result, root(), vehicles);
        return result;
    }

    private void findAllVehiclesWithTrip(int tripId, Set<Optional<Vehicle>> result, Node<Trip> node, VehicleAVL vehicle) {
        if (node == null) {
            return;
        }

        if (node.getElement().getId() == tripId) {
            Optional<Vehicle> foundVehicle = vehicle.findVehicleById(node.getElement().getVehicleId());
            result.add(foundVehicle);
        }

        findAllVehiclesWithTrip(tripId, result, node.getLeft(), vehicle);
        findAllVehiclesWithTrip(tripId, result, node.getRight(), vehicle);
    }
    public Set<Optional<Trip>> findTripById(int tripId) {
        Set<Optional<Trip>> result = new HashSet<>();
        findTripById(tripId, result, root());
        return result;
    }
    private void findTripById(int tripId, Set<Optional<Trip>> result, Node<Trip> node) {
        if (node == null) {
            return;
        }

        if (tripId == node.getElement().getId()) {
            Optional<Trip> foundTrip = Optional.of(node.getElement());
            result.add(foundTrip);
        }

        findTripById(tripId,result,node.getLeft());
        findTripById(tripId,result,node.getRight());

    }


}
