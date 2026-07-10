package pt.ipp.isep.dei.esinf.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.ToString;

import java.util.Objects;

@AllArgsConstructor
@Getter
@ToString
public class TripEntry implements Comparable<TripEntry>{
    private Coordinates coordinates;
    private TripExpenditures expenditures;
    private BatteryUsage batteryUsage;
    private FuelTrimBank trimBank;

    public TripEntry(Coordinates coordinates) {
        this.coordinates = coordinates;
    }

    @Override
    public int compareTo(TripEntry other) {
        return Integer.compare(this.coordinates.getTimeStamp(), other.coordinates.getTimeStamp());
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        TripEntry tripEntry = (TripEntry) o;
        return coordinates == tripEntry.coordinates && expenditures == tripEntry.expenditures && batteryUsage == tripEntry.batteryUsage && trimBank == tripEntry.trimBank;
    }

    @Override
    public int hashCode() {
        return Objects.hash(coordinates,expenditures,batteryUsage,trimBank);
    }


}
