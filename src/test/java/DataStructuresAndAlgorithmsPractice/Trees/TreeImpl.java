package DataStructuresAndAlgorithmsPractice.Trees;

import java.util.List;

class Node {
    int data;
    Node left, right;

    public Node(int data) {
        this.data = data;
        this.left = null;
        this.right = null;
    }
}

public class TreeImpl {

    Node root;

    public TreeImpl(int data) {
        root = new Node(data);
        root.left = null;
        root.right = null;
    }

    public int countNodes(Node root) {
        if (root == null) {
            return 0;
        }
        return 1 + countNodes(root.left) + countNodes(root.right);
    }

    public int leafNodes(Node root) {
        if (root == null) {
            return 0;
        }
        if (root.left == null && root.right == null) {
            return 1;
        }
        return leafNodes(root.left) + leafNodes(root.right);
    }

    public int sumOfNodes(Node root) {
        if (root == null) {
            return 0;
        }
        return root.data + sumOfNodes(root.left) + sumOfNodes(root.right);
    }

    public List<Integer> preOrderTraversal(Node root, List<Integer> result) {
        if (root == null) {
            return result;
        }
        result.add(root.data);
        preOrderTraversal(root.left, result);
        preOrderTraversal(root.right, result);
        return result;
    }

    public List<Integer> postOrderTraversal(Node root, List<Integer> result) {
        if (root == null) {
            return result;
        }
        postOrderTraversal(root.left, result);
        postOrderTraversal(root.right, result);
        result.add(root.data);
        return result;
    }

    public List<Integer> inOrderTraversal(Node root, List<Integer> result) {
        if (root == null) {
            return result;
        }
        inOrderTraversal(root.left, result);
        result.add(root.data);
        inOrderTraversal(root.right, result);
        return result;
    }

    public static void main(String[] args) {
        TreeImpl tree = new TreeImpl(1);
        tree.root.left = new Node(2);
        tree.root.right = new Node(3);

        tree.root.left.left = new Node(4);
        tree.root.left.right = new Node(5);

        tree.root.right.left = new Node(6);
        tree.root.right.right = new Node(7);

        List<Integer> result = new java.util.ArrayList<>();

        System.out.println(tree.countNodes(tree.root));
        System.out.println(tree.leafNodes(tree.root));
        System.out.println(tree.sumOfNodes(tree.root));
        System.out.println(tree.preOrderTraversal(tree.root, result));
        System.out.println(tree.postOrderTraversal(tree.root, result));
        System.out.println(tree.inOrderTraversal(tree.root, result));
    }
}