package pt.ipp.isep.dei.esinf.domain;

import pt.ipp.isep.dei.esinf.struct.tree.KDTree;

import java.util.*;

public class Exercicio6 {
    Exercicio4 exercicio4;
    //O(n)
    public static List<Trip> findTopNLongestTripsWithinArea(KDTree<Trip> originsTree, KDTree<Trip> destinationsTree, double minX, double maxX, double minY, double maxY,
            int N) {

        List<KDTree.KDNode<Trip>> originsInRangeNodes = originsTree.rangeSearch(minX, maxX , minY, maxY);

        List<KDTree.KDNode<Trip>> destinationsInRangeNodes = destinationsTree.rangeSearch(minX,maxX , minY, maxY);

        Set<Trip> tripsWithOriginInRange = new HashSet<>();
        for (KDTree.KDNode<Trip> node : originsInRangeNodes) {
            tripsWithOriginInRange.add(node.getElement());
        }

        Set<Trip> tripsWithDestinationInRange = new HashSet<>();
        for (KDTree.KDNode<Trip> node : destinationsInRangeNodes) {
            tripsWithDestinationInRange.add(node.getElement());
        }

        tripsWithOriginInRange.retainAll(tripsWithDestinationInRange);

        List<Trip> tripsWithinAreaList = new ArrayList<>(tripsWithOriginInRange);

        Collections.sort(tripsWithinAreaList, new Comparator<Trip>() {
            @Override
            public int compare(Trip trip1, Trip trip2) {
                int distanceComparison = Double.compare(trip2.getLength(), trip1.getLength());
                if (distanceComparison != 0) {
                    return distanceComparison;
                } else {
                    return trip1.compareTo(trip2);
                }
            }
        });
        int endIndex = Math.min(N, tripsWithinAreaList.size());
        return new ArrayList<>(tripsWithinAreaList.subList(0, endIndex));
    }

}
