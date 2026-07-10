package pt.ipp.isep.dei.esinf.struct.tree;

import pt.ipp.isep.dei.esinf.domain.Trip;
import pt.ipp.isep.dei.esinf.domain.Vehicle;
import pt.ipp.isep.dei.esinf.struct.auxiliary.TripVehicle;
import pt.ipp.isep.dei.esinf.struct.auxiliary.VehicleTrips;

import java.util.HashSet;
import java.util.Optional;
import java.util.Set;

public class VehicleAVL extends AVL<Vehicle> {
    public Optional<Vehicle> findVehicleById(int id) {
        return findVehicleById(id, root);
    }

    private Optional<Vehicle> findVehicleById(int id, Node<Vehicle> node) {
        if (node == null) {
            return Optional.empty();
        }

        if (id == node.getElement().getId()) {
            return Optional.of(node.getElement());
        }

        if (id < node.getElement().getId()) {
            return findVehicleById(id, node.getLeft());
        }

        return findVehicleById(id, node.getRight());
    }






}
