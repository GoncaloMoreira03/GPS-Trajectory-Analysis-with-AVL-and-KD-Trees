package pt.ipp.isep.dei.esinf.struct.tree;



public class AVL <E extends Comparable<E>> extends BST<E> {


    private int balanceFactor(Node<E> node){
        int heightL =0, heightR=0;

        if(node.getLeft() != null){
            heightL = height(node.getLeft());
        }
        if(node.getRight() != null){
            heightR = height(node.getRight());
        }

        return heightR - heightL;
    }

    private Node<E> rightRotation(Node<E> node){

        Node<E> leftson = node.getLeft();
        node.setLeft(leftson.getRight());
        leftson.setRight(node);
        node = leftson;
        return node;
    }

    private Node<E> leftRotation(Node<E> node){

        Node<E> rightson = node.getRight();
        node.setRight(rightson.getLeft());
        rightson.setLeft(node);
        node = rightson;
        return node;
    }

    private Node<E> twoRotations(Node<E> node){

        if (balanceFactor(node) < 0) {
            node.setLeft(leftRotation(node.getLeft()));
            node = rightRotation(node); }
        else {
            node.setRight(rightRotation(node.getRight()));
            node = leftRotation(node); }
        return node;
    }

    private Node<E> balanceNode(Node<E> node) {
        if (balanceFactor(node) < -1) {
            if (balanceFactor(node.getLeft()) > 0) {
                node = twoRotations(node);
            } else {
                node =rightRotation(node);

            }

        } else if (balanceFactor(node) > 1) {
            if (balanceFactor(node.getRight()) < -1) {
                node = twoRotations(node);
            } else {
                node = leftRotation(node);
            }

        }
        return node;
    }

    @Override
    public void insert(E element) {
        if (root == null) {
            root = new Node<>(element, null, null);
        } else {
            root = insert(element, root);
        }
    }

    private Node<E> insert(E element, Node<E> node) {
        if (node == null) {
            node = new Node<>(element, null, null);
            return node;
        }
        if (node.getElement().compareTo(element) == 0) {
            node.setElement(element);
        } else if (element.compareTo(node.getElement()) < 0) {
            node.setLeft(insert(element, node.getLeft()));
            node = balanceNode(node);

        } else {
            node.setRight(insert(element, node.getRight()));
            node = balanceNode(node);
        }

        return node;
    }

    @Override
    public void remove(E element){
        root = remove(element, root());
    }

    private Node<E> remove(E element, BST.Node<E> node) {
        if (node == null) {
            return null;    //throw new IllegalArgumentException("Element does not exist");
        }
        if (element.compareTo(node.getElement())==0) {
            // node is the Node to be removed
            if (node.getLeft() == null && node.getRight() == null) { //node is a leaf (has no childs)
                return null;
            }
            if (node.getLeft() == null) {   //has only right child
                return node.getRight();
            }
            if (node.getRight() == null) {  //has only left child
                return node.getLeft();
            }
            E min = smallestElement(node.getRight());
            node.setElement(min);
            node.setRight(remove(min, node.getRight()));
        }
        else if (element.compareTo(node.getElement()) < 0)
            node.setLeft( remove(element, node.getLeft()) );
        else
            node.setRight( remove(element, node.getRight()) );

        node = balanceNode(node);
        return node;
    }


    public boolean equals(Object otherObj) {

        if (this == otherObj)
            return true;

        if (otherObj == null || this.getClass() != otherObj.getClass())
            return false;

        AVL<E> second = (AVL<E>) otherObj;
        return equals(root, second.root);
    }

    public boolean equals(Node<E> root1, Node<E> root2) {
        if (root1 == null && root2 == null)
            return true;
        else if (root1 != null && root2 != null) {
            if (root1.getElement().compareTo(root2.getElement()) == 0) {
                return equals(root1.getLeft(), root2.getLeft())
                        && equals(root1.getRight(), root2.getRight());
            } else
                return false;
        }
        else return false;
    }
}
