package pt.ipp.isep.dei.esinf.domain;

import lombok.AllArgsConstructor;
import lombok.Getter;

@AllArgsConstructor
@Getter
public class BatteryUsage {
    private String airPower;
    private String heatPower;
    private String batteryCurrent;
    private String batterySoc;
    private String batteryVoltage;
}
