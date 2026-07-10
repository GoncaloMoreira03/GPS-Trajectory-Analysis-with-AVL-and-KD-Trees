package pt.ipp.isep.dei.esinf.struct.auxiliary;

import lombok.AllArgsConstructor;
import lombok.Getter;
import pt.ipp.isep.dei.esinf.domain.Trip;
import pt.ipp.isep.dei.esinf.domain.Vehicle;

import java.util.Set;

@AllArgsConstructor
@Getter
public class VehicleTrips {
    private Vehicle vehicle;
    private Set<Trip> trips;
}
