package pt.ipp.isep.dei.esinf.struct.tree;

import pt.ipp.isep.dei.esinf.domain.Trip;

import java.awt.geom.Point2D;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.Set;

public class KDTree<E extends Comparable<E>> extends BST<E> {

    public static class KDNode<E> extends BST.Node<E> {

        protected Point2D.Double coords;

        public KDNode(E e, KDNode<E> leftChild, KDNode<E> rightChild, double x, double y) {
            super(e, leftChild, rightChild);
            this.coords = new Point2D.Double(x, y);
        }




        public double getX() {
            return this.coords.getX();
        }

        public double getY() {
            return this.coords.getY();
        }

        public void setObject(KDNode<E> node) {
            this.setElement(node.getElement());
            this.setLeft(node.getLeft());
            this.setRight(node.getRight());
            this.coords = new Point2D.Double(node.getX(), node.getY());
        }
    }


    public E getElement(KDNode<E> node, double x, double y) {
        if (node == null) {
            return null;
        }
        // node has same coordinates as instance
        if ((Double.compare(node.getX(), x) == 0) && (Double.compare(node.getY(), y) == 0))
            return node.getElement();
        // node has even height (x is compared)
        if (height(node) % 2 == 0) {
            if (Double.compare(node.getX(), x) > 0)
                return getElement((KDNode<E>) node.getLeft(), x, y);
            else
                return getElement((KDNode<E>) node.getRight(), x, y);
        }
        // node has odd height (y is compared)
        else {
            if (Double.compare(node.getY(), y) > 0)
                return getElement((KDNode<E>) node.getLeft(), x, y);
            else
                return getElement((KDNode<E>) node.getRight(), x, y);
        }
    }

    public void insert(E element, double x, double y) {
        root = insert((KDNode<E>) root, new KDNode<>(element, null, null, x, y), true);
    }

    private KDNode<E> insert(KDNode<E> currentNode, KDNode<E> node, boolean divX) {
        if (currentNode == null)
            return new KDNode<>(node.getElement(), null, null, node.getX(), node.getY());



        int cmpResult = (divX ? cmpX : cmpY).compare(node, currentNode);

        if (cmpResult < 0) {
            if (currentNode.getLeft() == null)
                currentNode.setLeft(insert((KDNode<E>) currentNode.getLeft(), node, !divX));
            else
                insert((KDNode<E>) currentNode.getLeft(), node, !divX);
        } else if (currentNode.getRight() == null)
            currentNode.setRight(insert((KDNode<E>) currentNode.getRight(), node, !divX));
        else
            insert((KDNode<E>) currentNode.getRight(), node, !divX);

        return currentNode;
    }

    public KDNode<E> getRoot() {
        return (KDNode<E>)root;
    }

    //O(log(n))
    public E findNearestNeighbour(KDNode<E> node, double x, double y, KDNode<E> closestNode, boolean divX) {
        if (node == null)
            return null;

        double d = Point2D.distanceSq(node.coords.getX(), node.coords.getY(), x, y);
        double closestDist;

        if (closestNode != null) {
            closestDist = Point2D.distanceSq(closestNode.coords.getX(), closestNode.coords.getY(), x, y);
            if (closestDist > d)
                closestNode.setObject(node);
        } else {
            closestDist = Double.POSITIVE_INFINITY;
            if (closestDist > d) {
                closestNode = new KDNode<>(node.getElement(), null, null, node.getX(), node.getY());
                closestDist = d;
            }
        }

        double delta = divX ? x - node.coords.getX() : y - node.coords.getY();
        double delta2 = delta * delta;

        KDNode<E> node1 = delta < 0 ? (KDNode<E>) node.getLeft() : (KDNode<E>) node.getRight();
        KDNode<E> node2 = delta < 0 ? (KDNode<E>) node.getRight() : (KDNode<E>) node.getLeft();

        findNearestNeighbour(node1, x, y, closestNode, !divX);

        if (delta2 < closestDist)
            findNearestNeighbour(node2, x, y, closestNode, !divX);
        return closestNode.getElement();
    }

    //O(n)
    public List <KDNode<E>> rangeSearch(double xMin, double xMax, double yMin, double yMax) {
        double temp;

        if(yMax<yMin){
            temp=yMin;
            yMin=yMax;
            yMax=temp;
        }
        if(xMax<xMin){
            temp=xMin;
            xMin=xMax;
            xMax=temp;
        }
        List<KDNode<E>> result = new ArrayList<>();
        rangeSearchRec(getRoot(), xMin, xMax, yMin, yMax, 0, result);
        return result;
    }

    private void rangeSearchRec(KDNode<E> node, double xMin, double xMax, double yMin, double yMax, int depth, List<KDNode<E>> result) {
        if (node == null) {
            return;
        }



        double x = node.coords.getX();
        double y = node.coords.getY();

        if (x >= xMin && x <= xMax && y >= yMin && y <= yMax) {
            result.add(node);
        }

        if (depth % 2 == 0) {
            // Estamos comparando x-coordenadas
            if (xMin < x) {
                rangeSearchRec((KDNode<E>) node.getLeft(), xMin, xMax, yMin, yMax, depth + 1, result);
            }
            if (xMax >= x) {
                rangeSearchRec((KDNode<E>) node.getRight(), xMin, xMax, yMin, yMax, depth + 1, result);
            }
        } else {
            // Estamos comparando y-coordenadas
            if (yMin < y) {
                rangeSearchRec((KDNode<E>) node.getLeft(), xMin, xMax, yMin, yMax, depth + 1, result);
            }
            if (yMax >= y) {
                rangeSearchRec((KDNode<E>) node.getRight(), xMin, xMax, yMin, yMax, depth + 1, result);
            }
        }
    }


    private final Comparator<KDNode<E>> cmpX = new Comparator<KDNode<E>>() {
        @Override
        public int compare(KDNode<E> p1, KDNode<E> p2) {
            return Double.compare(p1.getX(), p2.getX());
        }
    };

    private final Comparator<KDNode<E>> cmpY = new Comparator<KDNode<E>>() {
        @Override
        public int compare(KDNode<E> p1, KDNode<E> p2) {
            return Double.compare(p1.getY(), p2.getY());
        }
    };

}

