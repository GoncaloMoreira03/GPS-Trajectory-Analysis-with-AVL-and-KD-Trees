package pt.ipp.isep.dei.esinf.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

import java.util.Objects;

@AllArgsConstructor
@Getter
public class Coordinates {
    private int timeStamp;
    private double latitude;
    private double longitude;

    @Override
    public String toString() {
        return String.format("(Timestamp: %d, Latitude: %.8f, Longitude: %.8f)", timeStamp, latitude, longitude);
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Coordinates coordinates = (Coordinates) o;
        return timeStamp == coordinates.timeStamp && Double.compare(coordinates.latitude, latitude) == 0 && Double.compare(coordinates.longitude, longitude) == 0;
    }

    @Override
    public int hashCode() {
        return Objects.hash(timeStamp, latitude, longitude);
    }
}
