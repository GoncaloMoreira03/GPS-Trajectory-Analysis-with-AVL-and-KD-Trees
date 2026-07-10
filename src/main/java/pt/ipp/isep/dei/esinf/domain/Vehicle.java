package pt.ipp.isep.dei.esinf.domain;

import lombok.AllArgsConstructor;
import lombok.EqualsAndHashCode;
import lombok.Getter;
import pt.ipp.isep.dei.esinf.struct.tree.TripAVL;

@AllArgsConstructor
@Getter
@EqualsAndHashCode(onlyExplicitlyIncluded = true)
public class Vehicle implements Comparable<Vehicle> {
    @EqualsAndHashCode.Include
    private int id;
    private String type;
    private String vehicleClass;
    private String engine;
    private String transmission;
    private String wheels;
    private String weight;

    //private TripAVL tripAVL = new TripAVL();

    public Vehicle(int id) {
        this.id = id;
    }

    @Override
    public int compareTo(Vehicle o) {
        return id-o.getId();
    }

    public int getId() {
        return id;
    }

    public String getType() {
        return type;
    }

    public String getVehicleClass() {
        return vehicleClass;
    }

    public String getEngine() {
        return engine;
    }

    public String getTransmission() {
        return transmission;
    }

    public String getWheels() {
        return wheels;
    }

    public String getWeight() {
        return weight;
    }
}
