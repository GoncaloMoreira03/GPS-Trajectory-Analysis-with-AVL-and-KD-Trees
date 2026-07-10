package pt.ipp.isep.dei.esinf.domain;
import pt.ipp.isep.dei.esinf.struct.tree.AVL;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;


public class Exercicio2 {
    private void estimateValues(AVL.Node<Trip> tripNode, AVL.Node<Vehicle> vehicleNode, double startDayNum, double endDayNum, Map<Integer, VehicleTripStatistics> statisticsMap) {
        if (tripNode != null) {

            // Obter o número do dia da viagem
            double tripDayNum = Double.parseDouble(tripNode.getElement().getDayNum());

            // Verificar se a viagem está dentro do intervalo de dias especificado
            if (tripDayNum >= startDayNum && tripDayNum <= endDayNum) {
                // Obter o ID do veículo associado à viagem
                int vehicleId = tripNode.getElement().getVehicleId();

                // Encontrar o tipo de veículo com o método findVehicleByType
                String vehicleType = findVehicleByType(vehicleNode, vehicleId);

                // Se o tipo de veículo for encontrado, atualizar as estatísticas através do metodo update statistics
                if (vehicleType != null) {
                    updateStatisticsForTripNode(tripNode, vehicleId, vehicleType, statisticsMap);
                }
            }

            // Recursivamente chamar estimateValues para o nó à esquerda
            estimateValues(tripNode.getLeft(), vehicleNode, startDayNum, endDayNum, statisticsMap);

            // Recursivamente chamar estimateValues para o nó à direita
            estimateValues(tripNode.getRight(), vehicleNode, startDayNum, endDayNum, statisticsMap);
        }
    }
    public String findVehicleByType(AVL.Node<Vehicle> vehicleNode, int id) {
        if (vehicleNode == null) {
            return null;
        }
        int vehicleId = vehicleNode.getElement().getId();
        if (vehicleId == id) {
            return vehicleNode.getElement().getType();
        } else if (id < vehicleId) {
            return findVehicleByType(vehicleNode.getLeft(), id);
        } else {
            return findVehicleByType(vehicleNode.getRight(), id);
        }
    }



    private void updateStatisticsForTripNode(AVL.Node<Trip> tripNode, int vehicleId, String vehicleType, Map<Integer, VehicleTripStatistics> statisticsMap) {
        if (!statisticsMap.containsKey(vehicleId)) {
            statisticsMap.put(vehicleId, new VehicleTripStatistics(vehicleType));
        }

        VehicleTripStatistics tripData = statisticsMap.get(vehicleId);
        for (TripEntry entry : tripNode.getElement().getEntries()) {
            tripData.updateStats(entry.getExpenditures().getSpeed(), entry.getExpenditures().getLoad(), entry.getExpenditures().getOat());
        }
    }

    public List<VehicleTripStatistics> valuesForInterval(AVL<Trip> tripTree, AVL<Vehicle> vehicleTree, double startDayNum, double endDayNum) {
        Map<Integer, VehicleTripStatistics> statisticsMap = new HashMap<>();
        estimateValues(tripTree.root(), vehicleTree.root(), startDayNum, endDayNum, statisticsMap);
        for (VehicleTripStatistics tripData : statisticsMap.values()) {
            tripData.calculateAverage();
        }
        return new ArrayList<>(statisticsMap.values());
    }
}