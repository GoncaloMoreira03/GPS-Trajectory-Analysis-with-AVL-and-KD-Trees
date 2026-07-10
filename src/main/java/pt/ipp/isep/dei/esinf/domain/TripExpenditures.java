package pt.ipp.isep.dei.esinf.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

//Non crucial items dor identification are Strings for ease with dealing with NaN
@AllArgsConstructor
@Getter
public class TripExpenditures {
    private Double speed;
    private String maf;
    private String rpm;
    private Double load;
    private Double oat;
    private String fuelRate;

    public Double getSpeed() {
        return speed;
    }

    public String getMaf() {
        return maf;
    }

    public String getRpm() {
        return rpm;
    }

    public Double getLoad() {return load;}

    public Double getOat() {
        return oat;
    }

    public String getFuelRate() {
        return fuelRate;
    }


}
