package DataStructuresAndAlgorithmsPractice.Trees;

import org.junit.Test;

public class SameTree {

    @Test
    public void test() {
        Node p = new Node(1);
        p.left = new Node(2);
        p.right = new Node(3);

        Node q = new Node(1);
        q.left = new Node(2);
        q.right = new Node(3);

        System.out.println(isSametree(p,q));
    }

    @Test
    public void test1() {
        Node p = new Node(1);
        p.left = new Node(2);
        p.right = new Node(3);

        Node q = new Node(1);
        q.left = new Node(2);
        q.right = new Node(4);

        System.out.println(isSametree(p,q));
    }

    public boolean isSametree(Node p, Node q) {
        if (p == null && q == null)
            return true;
        if (p == null || q == null || p.data!=q.data)
            return false;
        return isSametree(p.left, q.left) && isSametree(p.right, q.right);
    }
}
