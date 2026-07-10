package org.example;

import org.junit.jupiter.api.Test;
import pt.ipp.isep.dei.esinf.domain.*;
import pt.ipp.isep.dei.esinf.io.FileImporter;
import pt.ipp.isep.dei.esinf.struct.Trees;
import pt.ipp.isep.dei.esinf.struct.tree.KDTree;
import pt.ipp.isep.dei.esinf.struct.tree.TripAVL;

import java.util.List;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertTrue;

class Exercicio6Test {
    TripAVL tripAVL;
    Trees trees;
    private KDTree<Trip> origins;
    private KDTree<Trip> destinations;
    FileImporter importer;


    //Testo o metodo principal para uma amostra pequena
    @Test
    void smallSample() {
        tripAVL = new TripAVL();
        trees = new Trees(tripAVL);

        // Trip 1
        Trip trip1 = new Trip("trip1", 1, 1);
        trip1.addEntry(new TripEntry(new Coordinates(0, -83.9, 43))); // Origin
        trip1.addEntry(new TripEntry(new Coordinates(1000, -83.1, 43.1))); // Destination
        tripAVL.insert(trip1);

        Trip trip2 = new Trip("trip2", 2, 2);
        trip2.addEntry(new TripEntry(new Coordinates(0, 1, 2))); // Origin
        trip2.addEntry(new TripEntry(new Coordinates(20, 1, 2))); // Destination
        tripAVL.insert(trip2);
        origins = trees.getOriginTree();
        destinations = trees.getDestinationTree();

        double x1 = 42;
        double y1 = -85;
        double x2 = 43.5;
        double y2 = -83;
        int n = 1;

        List<Trip> result = Exercicio6.findTopNLongestTripsWithinArea(origins, destinations, x1, x2, y1, y2, n);

        assertEquals(1, result.size());
        assertEquals(trip1, result.get(0));

    }




    //Testo 4 trips todas com as coordenadas iguais
    @Test
    void verifyingSortingandSameCoordinates() {

        tripAVL = new TripAVL();
        trees = new Trees(tripAVL);
        Trip trip1 = new Trip("trip1", 1, 1);
        trip1.addEntry(new TripEntry(new Coordinates(0, 1, 1))); // Origin
        trip1.addEntry(new TripEntry(new Coordinates(1000, 1.1, 1.1))); // Destination
        tripAVL.insert(trip1);

        Trip trip2 = new Trip("trip2", 2, 2);
        trip2.addEntry(new TripEntry(new Coordinates(0, 1, 1))); // Origin
        trip2.addEntry(new TripEntry(new Coordinates(2000, 2, 2))); // Destination
        tripAVL.insert(trip2);

        Trip trip3 = new Trip("trip3", 3, 3);
        trip3.addEntry(new TripEntry(new Coordinates(0, 1, 1))); // Origin
        trip3.addEntry(new TripEntry(new Coordinates(3000, 3, 3))); // Destination
        tripAVL.insert(trip3);

        Trip trip4 = new Trip("trip4", 4, 4);
        trip4.addEntry(new TripEntry(new Coordinates(0, 1, 1))); // Origin
        trip4.addEntry(new TripEntry(new Coordinates(4000, 4, 4))); // Destination
        tripAVL.insert(trip4);

        origins = trees.getOriginTree();
        destinations = trees.getDestinationTree();

        double minX = -100;
        double minY = -10;
        double maxX = 100;
        double maxY = 150;
        int n = 4;

        List<Trip> result = Exercicio6.findTopNLongestTripsWithinArea(origins, destinations, minX, maxX , minY, maxY, n);

        assertEquals(4, result.size());


        assertEquals(4, result.get(0).getId());
        assertEquals(3, result.get(1).getId());
        assertEquals(2, result.get(2).getId());
        assertEquals(1,result.get(3).getId() );
    }

    //Testo o desempate entre viagens com o mesmo comprimento no entanto umas dentro da area de interesse e outras fora da area de interesse
    @Test
    public void testTieBreaker() {
        tripAVL = new TripAVL();
        trees = new Trees(tripAVL);

        double minX = 40;
        double minY = -90;
        double maxX = 45;
        double maxY = -80;

        double[][] coordsWithin = {
                {40, -89},
                {42, -88},
                {43, -87},
                {44, -86},
                {40.5, -85}
        };

        double[][] coordsOutside = {
                {10, -120},
                {20, -110},
                {30, -100},
                {50, -70},
                {60, -60}
        };

        // Inserir viagens com coordenadas dentro da área de interesse
        for (int i = 0; i < coordsWithin.length; i++) {
            Trip trip = new Trip("tripWithin" + (i+1), i+1, i+1);
            trip.addEntry(new TripEntry(new Coordinates(0, coordsWithin[i][1], coordsWithin[i][0]))); // Origem
            trip.addEntry(new TripEntry(new Coordinates(1000, coordsWithin[i][1] + 0.1, coordsWithin[i][0] + 0.1))); // Destino
            tripAVL.insert(trip);
        }

        // Inserir viagens com coordenadas fora da área de interesse
        for (int i = 0; i < coordsOutside.length; i++) {
            Trip trip = new Trip("tripOutside" + (i+1), i+6, i+6);
            trip.addEntry(new TripEntry(new Coordinates(0, coordsOutside[i][1], coordsOutside[i][0]))); // Origem
            trip.addEntry(new TripEntry(new Coordinates(1000, coordsOutside[i][1] + 0.1, coordsOutside[i][0] + 0.1))); // Destino
            tripAVL.insert(trip);
        }

        origins = trees.getOriginTree();
        destinations = trees.getDestinationTree();

        int n = 10;
        List<Trip> result = Exercicio6.findTopNLongestTripsWithinArea(origins, destinations, minX,maxX ,minY , maxY, n);

        assertEquals(5, result.size());

        for (int i = 0; i < 5; i++) {
            assertEquals((i+1), result.get(i).getId());

        }
    }


}

