package DataStructuresAndAlgorithmsPractice.LinkedList;


public class ReverseLinkdList {
    class Node {
        int data;
        Node next;  //reference to the next

        public Node(int ele) {
            data = ele;
            next = null;
        }
    }

    public Node head;

    public ReverseLinkdList() {
        head = null;
    }

    public void insertAtHead(int val) { //Make the given element as head
        // create a node
        Node newNode = new Node(val);
        //link to the next element
        newNode.next = head;
        head = newNode;
    }


    public void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public Node reverseLL(Node node) {
        Node temp = node;
        Node nxt = null;
        Node prey = null;
        while (temp != null) {
            nxt = temp.next;
            temp.next = prey;
            prey = temp;
            temp = nxt;
        }
        return prey;
    }

    public static void main(String[] args) {
        ReverseLinkdList rrl = new ReverseLinkdList();
        rrl.insertAtHead(1);
        rrl.insertAtHead(2);
        rrl.insertAtHead(3);
        rrl.insertAtHead(4);
        rrl.printList(rrl.head);
        Node revNode = rrl.reverseLL(rrl.head);
        System.out.println("______________");
        rrl.printList(revNode);
    }
}

