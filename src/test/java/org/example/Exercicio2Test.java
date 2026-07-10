package org.example;

import org.junit.Before;
import org.junit.Test;
import pt.ipp.isep.dei.esinf.domain.Exercicio2;
import pt.ipp.isep.dei.esinf.domain.Trip;
import pt.ipp.isep.dei.esinf.domain.Vehicle;
import pt.ipp.isep.dei.esinf.domain.VehicleTripStatistics;
import pt.ipp.isep.dei.esinf.io.FileImporter;
import pt.ipp.isep.dei.esinf.struct.Trees;
import pt.ipp.isep.dei.esinf.struct.tree.AVL;

import static org.junit.Assert.*;

import java.util.List;

public class Exercicio2Test {

    private Exercicio2 ex02;
    private AVL<Vehicle> vehicleTree;
    private List<VehicleTripStatistics> results;
    private List<VehicleTripStatistics> results2;
    private List<VehicleTripStatistics> results3;



    @Before
    public void setUp() {
        FileImporter fileImporter = new FileImporter();
        Trees trees = fileImporter.importTrees();
        AVL<Trip> tripTree = trees.getTripsExercicio2Test();
        AVL<Trip> tripTree2 = trees.getTripExercicio2Test2();

        this.vehicleTree = trees.getVehicles();

        double startDayNum1 = 155.5329374;
        double endDayNum1 = 155.8144791;

        double startDayNum2 = 157.9328827;
        double endDayNum2 = 161.7602353;

        double startDayNum3 = 160.0;
        double endDayNum3 = 170.0;

        this.ex02 = new Exercicio2();
        results = this.ex02.valuesForInterval(tripTree, this.vehicleTree, startDayNum1, endDayNum1);
        results2 = this.ex02.valuesForInterval(tripTree2, this.vehicleTree, startDayNum2, endDayNum2);
        results3 = this.ex02.valuesForInterval(tripTree, this.vehicleTree, startDayNum3, endDayNum3);

    }

    //Testo o meu metodo find

    @Test
    public void testFindVehicleByTypeWithImportedData() {

        // Assuming the imported data contains the expected values
        assertEquals("EV", ex02.findVehicleByType(vehicleTree.root(), 10));
        assertEquals("PHEV", ex02.findVehicleByType(vehicleTree.root(), 11));
        assertEquals("HEV", ex02.findVehicleByType(vehicleTree.root(), 5));
        assertEquals("ICE", ex02.findVehicleByType(vehicleTree.root(), 2));
        assertEquals(null, ex02.findVehicleByType(vehicleTree.root(), 631));
    }

    //Testo para um intervalo invalido
    @Test
    public void testIntervalNotFound() {
        assertTrue(results3.isEmpty());
    }



    //Dois tipos de veiculo diferentes
    @Test
    public void testMaxSpeedForEVFicheiroDeTestes1Ex2() {
        VehicleTripStatistics evStats = results.get(0);
        assertEquals(55.34999847, evStats.getMaxSpeed(), 0.0001);
    }
    @Test
    public void testMinSpeedForEVFicheiroDeTestes1Ex2() {
        VehicleTripStatistics evStats = results.get(0);
        assertEquals(54.87999725, evStats.getMinSpeed(), 0.0001);
    }
    @Test
    public void testAvgSpeedForEVFicheiroDeTestes1Ex2() {
        VehicleTripStatistics evStats = results.get(0);
        assertEquals(55.035712104285714, evStats.getAvgSpeed(), 0.0001);
    }
    @Test
    public void testMaxLoadForEVFicheiroDeTestes1Ex2() {
        VehicleTripStatistics evStats = results.get(0);
        assertEquals(Double.MIN_VALUE, evStats.getMaxLoad(), 0.0001);
    }
    @Test
    public void testMinLoadForEVFicheiroDeTestes1Ex2() {
        VehicleTripStatistics evStats = results.get(0);
        assertEquals(Double.MAX_VALUE, evStats.getMinLoad(), 0.0001);
    }
    @Test
    public void testAvgLoadForEVFicheiroDeTestes1Ex2() {
        VehicleTripStatistics evStats = results.get(0);
        assertTrue(Double.isNaN(evStats.getAvgLoad()));
    }
    @Test
    public void testMaxOATForEVFicheiroDeTestes1Ex2() {
        VehicleTripStatistics evStats = results.get(0);
        assertEquals(Double.MIN_VALUE, evStats.getMaxOAT(), 0.0001);
    }
    @Test
    public void testMinOATForEVFicheiroDeTestes1Ex2() {
        VehicleTripStatistics evStats = results.get(0);
        assertEquals(-2.5, evStats.getMinOAT(), 0.0001);
    }
    @Test
    public void testAvgOATForEVFicheiroDeTestes1Ex2() {
        VehicleTripStatistics evStats = results.get(0);
        assertEquals(-2.5, evStats.getAvgOAT(), 0.0001);
    }
    @Test
    public void testMaxSpeedForPHEVFicheiroDeTestes1Ex2() {
        VehicleTripStatistics phevStats = results.get(1);
        assertEquals(32.0, phevStats.getMaxSpeed(), 0.0001);
    }
    @Test
    public void testMinSpeedForPHEVFicheiroDeTestes1Ex2() {
        VehicleTripStatistics phevStats = results.get(1);
        assertEquals(27.52999878, phevStats.getMinSpeed(), 0.0001);
    }
    @Test
    public void testAvgSpeedForPHEVFicheiroDeTestes1Ex2() {
        VehicleTripStatistics phevStats = results.get(1);
        assertEquals(29.607142314285714, phevStats.getAvgSpeed(), 0.0001);
    }
    @Test
    public void testMaxLoadForPHEVFicheiroDeTestes1Ex2() {
        VehicleTripStatistics phevStats = results.get(1);
        assertEquals(Double.MIN_VALUE, phevStats.getMaxLoad(), 0.0001);
    }
    @Test
    public void testMinLoadForPHEVFicheiroDeTestes1Ex2() {
        VehicleTripStatistics phevStats = results.get(1);
        assertEquals(Double.MAX_VALUE, phevStats.getMinLoad(), 0.0001);
    }
    @Test
    public void testAvgLoadForPHEVFicheiroDeTestes1Ex2() {
        VehicleTripStatistics phevStats = results.get(1);
        assertTrue(Double.isNaN(phevStats.getAvgLoad()));
    }
    @Test
    public void testMaxOATForPHEVFicheiroDeTestes1Ex2() {
        VehicleTripStatistics phevStats = results.get(1);
        assertEquals(6.75, phevStats.getMaxOAT(), 0.0001);
    }
    @Test
    public void testMinOATForPHEVFicheiroDeTestes1() {
        VehicleTripStatistics phevStats = results.get(1);
        assertEquals(6.75, phevStats.getMinOAT(), 0.0001);
    }
    @Test
    public void testAvgOATForPHEVFicheiroDeTestes1() {
        VehicleTripStatistics phevStats = results.get(1);
        assertEquals(6.75, phevStats.getAvgOAT(), 0.0001);
    }




    //Dois tipos de veiculo iguais, com valores nulos e valores iguais para parametros diferentes
    @Test
    public void testMaxSpeedForICE1FicheiroDeTestes2() {
        VehicleTripStatistics ice1Stats = results2.get(0);
        assertEquals(4.9E-324, ice1Stats.getMaxSpeed(), 0.0001);
    }
    @Test
    public void testMinSpeedForICE1FicheiroDeTestes2() {
        VehicleTripStatistics ice1Stats = results2.get(0);
        assertEquals(0.0, ice1Stats.getMinSpeed(), 0.0001);
    }
    @Test
    public void testAvgSpeedForICE1FicheiroDeTestes2() {
        VehicleTripStatistics ice1Stats = results2.get(0);
        assertEquals(0.0, ice1Stats.getAvgSpeed(), 0.0001);
    }
    @Test
    public void testMaxLoadForICE1FicheiroDeTestes2() {
        VehicleTripStatistics ice1Stats = results2.get(0);
        assertEquals(26.66666794, ice1Stats.getMaxLoad(), 0.0001);
    }
    @Test
    public void testMinLoadForICE1FicheiroDeTestes2() {
        VehicleTripStatistics ice1Stats = results2.get(0);
        assertEquals(26.66666794, ice1Stats.getMinLoad(), 0.0001);
    }
    @Test
    public void testMaxOATForICE1FicheiroDeTestes2() {
        VehicleTripStatistics ice1Stats = results2.get(0);
        assertEquals(3.0, ice1Stats.getMaxOAT(), 0.0001);
    }
    @Test
    public void testMinOATForICE1FicheiroDeTestes2() {
        VehicleTripStatistics ice1Stats = results2.get(0);
        assertEquals(3.0, ice1Stats.getMinOAT(), 0.0001);
    }
    @Test
    public void testAvgOATForICE1FicheiroDeTestes2() {
        VehicleTripStatistics ice1Stats = results2.get(0);
        assertEquals(3.0, ice1Stats.getAvgOAT(), 0.0001);
    }
    @Test
    public void testMaxSpeedForICE2FicheiroDeTestes2() {
        VehicleTripStatistics ice2Stats = results2.get(1);
        assertEquals(68.0, ice2Stats.getMaxSpeed(), 0.0001);
    }
    @Test
    public void testMinSpeedForICE2FicheiroDeTestes2() {
        VehicleTripStatistics ice2Stats = results2.get(1);
        assertEquals(62.0, ice2Stats.getMinSpeed(), 0.0001);
    }
    @Test
    public void testAvgSpeedForICE2FicheiroDeTestes2() {
        VehicleTripStatistics ice2Stats = results2.get(1);
        assertEquals(65.25, ice2Stats.getAvgSpeed(), 0.0001);
    }
    @Test
    public void testMaxLoadForICE2FicheiroDeTestes2() {
        VehicleTripStatistics ice2Stats = results2.get(1);
        assertEquals(Double.MIN_VALUE, ice2Stats.getMaxLoad(), 0.0001);
    }
    @Test
    public void testMinLoadForICE2FicheiroDeTestes2() {
        VehicleTripStatistics ice2Stats = results2.get(1);
        assertEquals(Double.MAX_VALUE, ice2Stats.getMinLoad(), 0.0001);
    }
    @Test
    public void testAvgLoadForICE2FicheiroDeTestes2() {
        VehicleTripStatistics ice2Stats = results2.get(1);
        assertTrue(Double.isNaN(ice2Stats.getAvgLoad()));
    }
    @Test
    public void testMaxOATForICE2FicheiroDeTestes2() {
        VehicleTripStatistics ice2Stats = results2.get(1);
        assertEquals(Double.MIN_VALUE, ice2Stats.getMaxOAT(), 0.0001);
    }
    @Test
    public void testMinOATForICE2FicheiroDeTestes2() {
        VehicleTripStatistics ice2Stats = results2.get(1);
        assertEquals(Double.MAX_VALUE, ice2Stats.getMinOAT(), 0.0001);
    }
    @Test
    public void testAvgOATForICE2FicheiroDeTestes2() {
        VehicleTripStatistics ice2Stats = results2.get(1);
        assertTrue(Double.isNaN(ice2Stats.getAvgOAT()));
    }
}

