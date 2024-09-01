package recursive_binary_search_tree;

public class BinarySearchTree {

    Node root;


    class Node {
        public int value;
        public Node left;
        public Node right;

        Node(int value) {
            this.value = value;
        }
    }

    public int minValue(Node curNode) {
        if (curNode.left != null) {
            return minValue(curNode.left);
        } else {
            return curNode.value;
        }
    }

    private Node deleteNode(Node curNode, int value) {
        if (curNode == null) {
            return null;
        }
        if (value < curNode.value) {
            curNode.left = deleteNode(curNode.left, value);
        } else if (value > curNode.value) {
            curNode.right = deleteNode(curNode.right, value);
        } else {
            if (curNode.left == null && curNode.right == null) {
                return null;
            } else if (curNode.left == null) {
                return curNode.right;
            } else if (curNode.right == null) {
                return curNode.left;
            } else {
                int subTreeMin = minValue(curNode.right);
                curNode.value = subTreeMin;
                curNode.right = deleteNode(curNode.right, subTreeMin);
            }
        }
        return curNode;
    }

    public void deleteNode(int value) {
        deleteNode(root, value);
    }

    private Node rInsert(Node curNode, int value) {
        if (curNode == null) {
            return new Node(value);
        }
        if (value < curNode.value) {
            curNode.left = rInsert(curNode.left, value);
        } else if (value > curNode.value) {
            curNode.right = rInsert(curNode.right, value);
        }
        return curNode;
    }

    public void rInsert(int value) {
        if (root == null) {
            root = new Node(value);
        }
        rInsert(root, value);
    }

    public boolean rContains(int value) {
        return rContains(root, value);
    }

    private boolean rContains(Node curNode, int value) {
        // base case
        if (curNode == null) {
            return false;
        }
        if (curNode.value == value) {
            return true;
        }

        if (value < curNode.value) {
            return rContains(curNode.left, value);
        } else {
            return rContains(curNode.right, value);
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

}


