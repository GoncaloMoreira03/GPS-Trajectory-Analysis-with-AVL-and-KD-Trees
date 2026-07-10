package pt.ipp.isep.dei.esinf.io;

import pt.ipp.isep.dei.esinf.domain.*;
import pt.ipp.isep.dei.esinf.struct.Trees;
import pt.ipp.isep.dei.esinf.struct.tree.KDTree;
import pt.ipp.isep.dei.esinf.struct.tree.TripAVL;
import pt.ipp.isep.dei.esinf.struct.tree.VehicleAVL;

import java.io.InputStream;
import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

public class FileImporter {
    public FileImporter() {
    }

    public Trees importTrees() {
        VehicleAVL vehicles = new VehicleAVL();
        TripAVL trips = new TripAVL();
        TripAVL tripsExercicio2Test = new TripAVL();
        TripAVL tripsExercicio2Test2 = new TripAVL();
        TripAVL tripAVLTest = new TripAVL();

        InputStream vedIceHev = getClass().getClassLoader().getResourceAsStream("VED_Static_Data_ICE&HEV.csv");
        InputStream vedPhevEv = getClass().getClassLoader().getResourceAsStream("VED_Static_Data_PHEV&EV.csv");
        InputStream vedWeek = getClass().getClassLoader().getResourceAsStream("VED_180404_week.csv");
        InputStream vedWeekTest = getClass().getClassLoader().getResourceAsStream("test.csv");

        InputStream test1 = getClass().getClassLoader().getResourceAsStream("FicheiroDeTestes1Ex2.csv");
       InputStream test2 = getClass().getClassLoader().getResourceAsStream("FicheiroDeTestes2Ex2.csv");

        importVehicles(vehicles, vedIceHev);
        importVehicles(vehicles, vedPhevEv);
        importTrips(trips, vedWeek);
        importTrips(tripAVLTest, vedWeekTest);

        importTrips(tripsExercicio2Test, test1);
        importTrips(tripsExercicio2Test2, test2);

        return new Trees(trips, vehicles, tripsExercicio2Test, tripAVLTest, tripsExercicio2Test2);
    }

    private void importTrips(TripAVL trips, InputStream stream) {
        Scanner sc = new Scanner(stream);
        Map<Integer, Map<Integer,Trip>> tripVehicleMap = new HashMap<>();
        sc.nextLine();
        while (sc.hasNextLine()) {
            String[] line = sc.nextLine().split(",");
            int tripId = Integer.parseInt(line[2]);
            int vehicleId = Integer.parseInt(line[1]);

            if (!tripVehicleMap.containsKey(tripId)){
                tripVehicleMap.put(tripId,new HashMap<>());
            }

            Map<Integer,Trip> vehicleMap = tripVehicleMap.get(tripId);

            if (!vehicleMap.containsKey(vehicleId)){
                vehicleMap.put(vehicleId,new Trip(
                        line[0],
                        vehicleId,
                        tripId
                ));
            }
            Trip t = tripVehicleMap.get(tripId).get(vehicleId);
            Coordinates coordinates = new Coordinates(
                    Integer.parseInt(line[3]),
                    Double.parseDouble(line[4]),
                    Double.parseDouble(line[5]));

            TripExpenditures expenditures = new TripExpenditures(
                    Double.parseDouble(line[6]),
                    line[7],
                    line[8],
                    Double.parseDouble(line[9]),
                    Double.parseDouble(line[10]),
                    line[11]);
            BatteryUsage batteryUsage = new BatteryUsage(
                    line[12],
                    line[13],
                    line[14],
                    line[15],
                    line[16]
            );

            FuelTrimBank fuelTrimBank = new FuelTrimBank(
                    line[17],
                    line[18],
                    line[19],
                    line[20]
            );

            TripEntry tripEntry = new TripEntry(coordinates, expenditures, batteryUsage, fuelTrimBank);
            t.addEntry(tripEntry);
        }

        for (Map<Integer,Trip> vehicleMaps : tripVehicleMap.values()) {
            for (Trip trip : vehicleMaps.values()) {
                trips.insert(trip);
            }
        }

    }

    private void importVehicles(VehicleAVL vehicles, InputStream stream) {
        Scanner sc = new Scanner(stream);
        sc.nextLine();
        while (sc.hasNextLine()) {
            String[] line = sc.nextLine().split(",");
            Vehicle v = new Vehicle(Integer.parseInt(line[0]), line[1], line[2], line[3], line[4], line[5], line[6]);
            vehicles.insert(v);
        }
    }
}
