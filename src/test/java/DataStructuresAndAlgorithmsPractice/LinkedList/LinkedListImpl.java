package DataStructuresAndAlgorithmsPractice.LinkedList;

public class LinkedListImpl {

    class Node {
        int data;
        Node next;  //reference to the next

        public Node(int ele) {
            data = ele;
            next = null;
        }
    }

    public Node head;

    public LinkedListImpl() {
        head = null;
    }

    public void insertAtHead(int val) { //Make the given element as head
        // create a node
        Node newNode = new Node(val);
        //link to the next element
        newNode.next = head;
        head = newNode;
    }

    public void insertAtTail(int val) {
        // create a node
        Node newNode = new Node(val);
        Node temp = head;
        if (head == null) {
            head = newNode;
            return;
        }
        while (temp.next != null) {
            temp = temp.next;
        }
        temp.next = newNode;
    }

    public void inserAtPos(int val, int pos) {
        // create a node
        Node newNode = new Node(val);
        if (pos == 1) {
            newNode.next = head;
            head = newNode;
        }
        Node temp = head;
        for (int i = 2; i < pos && temp != null; i++) {
            temp = temp.next;
        }
        assert temp != null;
        newNode.next = temp.next;
        temp.next = newNode;
    }

    public void deleteFromHead() {
        if (head.next == null) {
            head = null;
        }
        Node temp = head;
        head = head.next;
        temp = null;
    }

    public void deleteFromTail() {
        if (head.next == null)
            head = null;
        Node temp = head;
        while (temp.next.next != null) {
            temp = temp.next;
        }
        temp.next = null;
    }

    public void deleteFromAnyPos(int pos) {
        if (pos == 1) {
            Node temp = head;
            head = head.next;
            temp = null;
        }
        Node temp = head;
        for (int i = 2; i < pos && temp != null; i++) {
            temp = temp.next;
        }
        Node nodeToDelete = temp.next;
        temp.next = nodeToDelete.next;
    }

    public void printList(Node head) {
        Node temp = head;
        while (temp != null) {
            System.out.println(temp.data);
            temp = temp.next;
        }
    }

    public static void main(String[] args) {
        LinkedListImpl list = new LinkedListImpl();
        list.insertAtHead(10);
        list.insertAtHead(10);
        list.insertAtTail(20);
        System.out.println("-----------------");
        list.printList(list.head);
        list.inserAtPos(30, 3);
        list.insertAtHead(40);
        list.insertAtTail(50);
        System.out.println("-----------------");
        list.printList(list.head);
        list.deleteFromHead();
        list.deleteFromTail();
        list.deleteFromAnyPos(3);
        System.out.println("-----------------");
        list.printList(list.head);
    }
}
