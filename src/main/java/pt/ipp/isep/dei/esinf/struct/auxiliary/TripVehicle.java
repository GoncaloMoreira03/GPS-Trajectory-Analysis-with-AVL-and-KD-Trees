package pt.ipp.isep.dei.esinf.struct.auxiliary;

import lombok.AllArgsConstructor;
import lombok.Getter;
import pt.ipp.isep.dei.esinf.domain.Trip;
import pt.ipp.isep.dei.esinf.domain.Vehicle;

@AllArgsConstructor
@Getter
public class TripVehicle {
    private Trip trip;
    private Vehicle vehicle;
}
