package tree_travelsal;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.Queue;

public class BinarySearchTree {

    private Node root;

    static class Node {
        public int value;
        public Node left;
        public Node right;

        Node(int value) {
            this.value = value;
        }
    }

    public boolean insert(int value) {
        Node newNode = new Node(value);
        if (root == null) {
            root = newNode;
            return true;
        }
        Node temp = root;
        while (true) {
            if (newNode.value == temp.value) return false;
            if (newNode.value < temp.value) {
                if (temp.left == null) {
                    temp.left = newNode;
                    return true;
                }
                temp = temp.left;
            } else {
                if (temp.right == null) {
                    temp.right = newNode;
                    return true;
                }
                temp = temp.right;
            }
        }
    }

    public boolean contains(int value) {
        if (root == null) return false;
        Node temp = root;
        while (temp != null) {
            if (value < temp.value) {
                temp = temp.left;
            } else if (value > temp.value) {
                temp = temp.right;
            } else {
                return true;
            }
        }
        return false;
    }

    public ArrayList<Integer> BFS() {
        Node curNode = root;
        Queue<Node> queue = new LinkedList<>();
        queue.add(curNode);
        ArrayList<Integer> result = new ArrayList<>();
        while (!queue.isEmpty()) {
            curNode = queue.remove();
            result.add(curNode.value);
            if (curNode.left != null) {
                queue.add(curNode.left);
            }
            if (curNode.right != null) {
                queue.add(curNode.right);
            }
        }
        return result;
    }


    /**
     * Performs a Depth-First Search traversal of the Binary Search Tree using the Pre-order technique.
     *
     * @return An ArrayList of integers representing the values of the nodes in the Binary Search Tree
     * in the order they were visited during the traversal.
     */
    public ArrayList<Integer> DFSPreOrder() {
        ArrayList<Integer> result = new ArrayList<>();

        class Traverse {
            Traverse(Node root) {
                result.add(root.value);
                if (root.left != null) {
                    new Traverse(root.left);
                }
                if (root.right != null) {
                    new Traverse(root.right);
                }
            }
        }
        new Traverse(this.root);
        return result;
    }

    public ArrayList<Integer> DFSPostOrder() {
        ArrayList<Integer> result = new ArrayList<>();

        class Traverse {
            Traverse(Node root) {
                if (root.left != null) {
                    new Traverse(root.left);
                }
                if (root.right != null) {
                    new Traverse(root.right);
                }
                result.add(root.value);
            }
        }
        new Traverse(this.root);
        return result;
    }

    public ArrayList<Integer> DFSInOrder() {
        ArrayList<Integer> result = new ArrayList<>();

        class Traverse {
            Traverse(Node root) {
                if (root.left != null) {
                    new Traverse(root.left);
                }
                result.add(root.value);
                if (root.right != null) {
                    new Traverse(root.right);
                }
            }
        }
        new Traverse(this.root);
        return result;
    }

}


