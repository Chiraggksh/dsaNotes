package dsaNotes.LinkedList;

//linked list ki whole class in one go:

class LinkedList {

    // ---------- Node Definition ----------
    private class Node {
        int data;
        Node next;

        Node(int data) {
            this.data = data;
            this.next = null;
        }
    }

    // ---------- LinkedList Properties ----------
    private Node head;
    private Node tail;
    private int size;

    // ---------- Constructor ----------
    public LinkedList() {
        head = null;
        tail = null;
        size = 0;
    }

    // ---------- Add at First ----------
    public void addFirst(int data) {
        Node newNode = new Node(data);

        if (head == null) {        // empty list
            head = tail = newNode;
        } else {
            newNode.next = head;
            head = newNode;
        }
        size++;
    }

    // ---------- Add at Last ----------
    public void addLast(int data) {
        Node newNode = new Node(data);

        if (head == null) {        // empty list
            head = tail = newNode;
        } else {
            tail.next = newNode;
            tail = newNode;
        }
        size++;
    }

    // ---------- Remove First ----------
    public void removeFirst() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head == tail) {        // only one element
            head = tail = null;
        } else {
            head = head.next;
        }
        size--;
    }

    // ---------- Remove Last ----------
    public void removeLast() {
        if (head == null) {
            System.out.println("List is empty");
            return;
        }

        if (head == tail) {        // only one element
            head = tail = null;
        } else {
            Node temp = head;
            while (temp.next != tail) {
                temp = temp.next;
            }
            temp.next = null;
            tail = temp;
        }
        size--;
    }

    // ---------- Print LinkedList ----------
    public void print() {
        if (head == null) {
            System.out.println("NULL");
            return;
        }

        Node temp = head;
        while (temp != null) {
            System.out.print(temp.data + " -> ");
            temp = temp.next;
        }
        System.out.println("NULL");
    }

    // ---------- Get Size ----------
    public int size() {
        return size;
    }

    // ---------- Getter for Head (IMPORTANT for reverse logic) ----------
    public Node getHead() {
        return head;
    }

    // ---------- Setter for Head (IMPORTANT for reverse logic) ----------
    public void setHead(Node head) {
        this.head = head;
    }
}
