package pt.ipp.isep.dei.esinf.domain;

public class VehicleTripStatistics {
    private String vehicleType;
    private double maxSpeed;
    private double minSpeed;
    private double avgSpeed;
    private double maxLoad;
    private double minLoad;
    private double avgLoad;
    private double maxOAT;
    private double minOAT;
    private double avgOAT;
    private int count;

    public VehicleTripStatistics(String vehicleType) {
        this.vehicleType = vehicleType;
        this.maxSpeed = Double.MIN_VALUE;
        this.minSpeed = Double.MAX_VALUE;
        this.maxLoad = Double.MIN_VALUE;
        this.minLoad = Double.MAX_VALUE;
        this.maxOAT = Double.MIN_VALUE;
        this.minOAT = Double.MAX_VALUE;
        this.avgSpeed = 0.0;
        this.avgLoad = 0.0;
        this.avgOAT = 0.0;
    }

    public void updateStats(double speed, double load, double oat) {
        if (speed > maxSpeed) {
            maxSpeed = speed;
        }
        if (speed < minSpeed) {
            minSpeed = speed;
        }
        if (load > maxLoad) {
            maxLoad = load;
        }
        if (load < minLoad) {
            minLoad = load;
        }
        if (oat > maxOAT) {
            maxOAT = oat;
        }
        if (oat < minOAT) {
            minOAT = oat;
        }

        count++;
        avgSpeed += speed;
        avgLoad += load;
        avgOAT += oat;
    }

    public void calculateAverage() {
        avgSpeed /= count;
        avgLoad /= count;
        avgOAT /= count;
    }

    public String getVehicleType() {
        return vehicleType;
    }

    public double getMaxSpeed() {
        return maxSpeed;
    }

    public double getMinSpeed() {
        return minSpeed;
    }

    public double getAvgSpeed() {
        return avgSpeed;
    }

    public double getMaxLoad() {
        return maxLoad;
    }

    public double getMinLoad() {
        return minLoad;
    }

    public double getAvgLoad() {
        return avgLoad;
    }

    public double getMaxOAT() {
        return maxOAT;
    }

    public double getMinOAT() {
        return minOAT;
    }

    public double getAvgOAT() {
        return avgOAT;
    }

    public int getCount() {
        return count;
    }

    public String toString() {
        return "Vehicle Type: " + vehicleType + "\n" +
                "Max Speed: " + maxSpeed + "\n" +
                "Min Speed: " + minSpeed + "\n" +
                "Avg Speed: " + avgSpeed + "\n" +
                "Max Load: " + maxLoad + "\n" +
                "Min Load: " + minLoad + "\n" +
                "Avg Load: " + avgLoad + "\n" +
                "Max OAT: " + maxOAT + "\n" +
                "Min OAT: " + minOAT + "\n" +
                "Avg OAT: " + avgOAT + "\n";
    }
}