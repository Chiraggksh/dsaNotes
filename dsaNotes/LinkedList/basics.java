package dsaNotes.LinkedList;


/*What is linked list?

bhai arrays are fixed size: contiguous location p hota h in computer memory -- ek ke baad ek hota h
linked list can increse/ decrease the size but they are not in contiguous location: data can be anywhere : not ki ek ke baad ek
so they are stored like data and next thats itt and random next ki value null hoti h

where it is used? : it is used in stacks, queues,......in real life it is always used in browser: ki frwd ate jatee h and then back bhi jaa skte ho routes mee
 so linked list me data and ptr aegaa tohhh u self define the datatype of linked list

what about memory space?: integer 4 bytes, //read about this from article + video

*/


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
