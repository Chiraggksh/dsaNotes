package dsaNotes.LinkedList;


/*What is linked list?

bhai arrays are fixed size: contiguous location p hota h in computer memory -- ek ke baad ek hota h
linked list can increse/ decrease the size but they are not in contiguous location: data can be anywhere : not ki ek ke baad ek
so they are stored like data and next thats itt and random next ki value null hoti h

where it is used? : it is used in stacks, queues,......in real life it is always used in browser: ki frwd ate jatee h and then back bhi jaa skte ho routes mee
 so linked list me data and ptr aegaa tohhh u self define the datatype of linked list

what about memory space?: integer 4 bytes, but node can differ based on system 32 bit h yaa 64 bit h so it takes 4 bytes or 8 bytes //read about this from article + video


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

    //-------------add by position-----------
    public void addByPos(int k, int data) {

    // Create new node
    Node newNode = new Node(data);

    // Case 1: Invalid position
    if (k <= 0) {
        System.out.println("Invalid position");
        return;
    }

    // Case 2: Insert at beginning
    if (k == 1) {
        newNode.next = head;
        head = newNode;

        if (tail == null) { // if list was empty
            tail = newNode;
        }

        size++;
        return;
    }

    Node temp = head;
    int count = 1;

    // Traverse to (k-1)th node
    while (count < k - 1 && temp != null) {
        temp = temp.next;
        count++;
    }

    // Case 3: Position out of bounds
    if (temp == null) {
        System.out.println("Position out of bounds");
        return;
    }

    // Insert node
    newNode.next = temp.next;
    temp.next = newNode;

    // Case 4: If inserted at last → update tail
    if (newNode.next == null) {
        tail = newNode;
    }

    size++;
}

    //----------------add by value-------------
    public void insertBeforeValue(int target, int data) {

    Node newNode = new Node(data);

    // Case 1: Empty list
    if (head == null) {
        System.out.println("List is empty");
        return;
    }

    // Case 2: Target is at head
    if (head.data == target) {
        newNode.next = head;
        head = newNode;

        if (tail == null) { // safety (when list had 1 node)
            tail = newNode;
        }

        size++;
        return;
    }

    Node temp = head;

    // Traverse to node BEFORE target
    while (temp.next != null && temp.next.data != target) {
        temp = temp.next;
    }

    // Case 3: Target not found
    if (temp.next == null) {
        System.out.println("Value not found");
        return;
    }

    // Case 4: Insert before target
    newNode.next = temp.next;
    temp.next = newNode;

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


    //---------remove by position-------------
    /* isme bhaii bht cases ka dhyaan rkhna h ki k exceed na hora ho size se ya k=1 ya k= last ho to delfirst and del end ka logic lgega ni toh middle ka logic alg hogaa aisa kchh
    
    */

    public void removeByPos(int k) {

    if (k <= 0 || head == null) {
        System.out.println("Invalid position");
        return;
    }

    // Case 1: remove first node
    if (k == 1) {
        removeFirst();
        return;
    }

    Node temp = head;

    // Move to (k-1)th node
    for (int i = 1; i < k - 1 && temp != null; i++) {
        temp = temp.next;
    }

    // Invalid position
    if (temp == null || temp.next == null) {
        System.out.println("Position out of bounds"); //this means size>k
        return;
    }

    // Case 2: remove last node
    if (temp.next == tail) {
        removeLast();
        return;
    }

    // Case 3: remove middle node
    temp.next = temp.next.next;   //main logic of whole function
    size--;
}

    //-------------remove by value------------
    public void removeByValue(int key) {

    // Case 1: Empty list
    if (head == null) {
        System.out.println("List is empty");
        return;
    }

    // Case 2: Value at head
    if (head.data == key) {
        removeFirst();
        return;
    }

    Node temp = head;

    // Traverse to find the node before target
    while (temp.next != null && temp.next.data != key) {
        temp = temp.next;
    }

    // Case 3: Value not found
    if (temp.next == null) {
        System.out.println("Value not found");
        return;
    }

    // Case 4: Value at tail
    if (temp.next == tail) {
        removeLast();
        return;
    }

    // Case 5: Middle node
    temp.next = temp.next.next;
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

//all of this traversing and searching and finding length takes 0(n) time complexity : for searching worst: 0(n), best 0(1) and avg 0(n/2)

/* delete node in linked list 237 
bhaii genwin question h isme delete to krni h node ki 1->2->3->4->5 h and target 3 h to 1->2->4->5 bnjae u dont need to delete that particular bss data ni hona chahie vo and end vala kbhi ni hogaa so hogyaa sort
best approach ye h node jo diaa h udhr se traverse kro and aage ki value usme dalte rhooo and bchega end vala to usko delete krdenaa simpleeee (delete hojaegaa agar prev node leliaa tohhh)
 */

// class LC237 {
//     public void deleteNode(ListNode node) {
//         ListNode temp=node;
//         ListNode prev=null;

//         while(temp.next!=null){
//             temp.val=temp.next.val;
//             prev=temp;
//             temp=temp.next;
//         }
        
//         prev.next=null;
//     }
// }


class Main{
    public static void main(String[] args) {
        LinkedList ll=new LinkedList();
        ll.addLast(1);
        ll.addLast(2);
        ll.addLast(3);
        ll.addLast(4);
        ll.addLast(5);
        ll.print();
        ll.removeByValue(4);
        ll.print();
    }
}