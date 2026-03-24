package dsaNotes.LinkedList;


/*What is linked list?

bhai arrays are fixed size: contiguous location p hota h in computer memory -- ek ke baad ek hota h
linked list can increse/ decrease the size but they are not in contiguous location: data can be anywhere : not ki ek ke baad ek
so they are stored like data and next thats itt and random next ki value null hoti h

where it is used? : it is used in stacks, queues,......in real life it is always used in browser: ki frwd ate jatee h and then back bhi jaa skte ho routes mee
 so linked list me data and ptr aegaa tohhh u self define the datatype of linked list

what about memory space?: integer 4 bytes, but node can differ based on system 32 bit h yaa 64 bit h so it takes 4 bytes or 8 bytes //read about this from article + video


*/

/* static ka mtlbb?
static: mtlb belongs to class not to object
static me ek shared copy hoti h unlike objects (inki own copy hoti h)

3 tarike ki memory: heap (objects), stack (methods calls), metaspace (class level data): static stored in metaspace not inside objects

eg:
class Student {
    String name;        // instance variable
    static String college;  // static variable
}

if you create
Student s1 = new Student();
Student s2 = new Student();

Heap:
[s1: name]
[s2: name]

Method Area:
college (only ONE copy)

aisa kch hojata h

iska usage tb aajta h ki ek brr value change krdi toh sare objects ki same vahi value rhegiii jo jo object bnege us class ke

static methods can only directly access static data kyuki static methods belong to class and instance variable belongs to object-> static ko ni pta which object to use 

jvm calls main without making any object hence psvm

 */


//linked list ki whole class in one go:

class LinkedList {

    // ---------- Node Definition ----------
    private static class Node {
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
        } else {  //either use tail or u can traverse by temp by doing while temp.next!=null and aage bdhta jaegaa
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
            while (temp.next != tail) { //or temp.next.next!=null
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
    

    // Convert Array to Linked List
    public static Node arrayToLL(int arr[]) {
        if (arr.length == 0) return null;

        Node head = new Node(arr[0]); // first element
        Node temp = head;

        for (int i = 1; i < arr.length; i++) {
            Node newNode = new Node(arr[i]);
            temp.next = newNode;
            temp = newNode;
        }

        return head;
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


// class Main{
//     public static void main(String[] args) {
//         LinkedList ll=new LinkedList();
//         ll.addLast(1);
//         ll.addLast(2);
//         ll.addLast(3);
//         ll.addLast(4);
//         ll.addLast(5);
//         ll.print();
//         ll.removeByValue(4);
//         ll.print();
//     }
// }

/* doubly linked list?

that can move out in both directions: jisme next ke sath sath prev bhi hotaa h
 */

class DoublyLinkedList {

    static class Node {
        int data;
        Node prev;
        Node next;

        Node(int data) {
            this.data = data;
            this.prev = null;
            this.next = null;
        }
    }

    Node head = null;

    // 1. Insert at Beginning
    public void insertAtHead(int data) {
        Node newNode = new Node(data);

        if (head != null) {
            head.prev = newNode;
            newNode.next = head;
        }

        head = newNode;
    }

    // 2. Insert at End
    public void insertAtTail(int data) {
        Node newNode = new Node(data);

        if (head == null) {
            head = newNode;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.next = newNode;
        newNode.prev = temp;
    }

    // 3. Insert at Position (1-based index)
    public void insertAtPosition(int pos, int data) {
        if (pos == 1) {
            insertAtHead(data);
            return;
        }

        Node newNode = new Node(data);
        Node temp = head;

        for (int i = 1; i < pos - 1 && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) return;

        newNode.next = temp.next;

        if (temp.next != null) {
            temp.next.prev = newNode;
        }

        temp.next = newNode;
        newNode.prev = temp;
    }

    // 4. Delete from Beginning
    public void deleteFromHead() {
        if (head == null) return;

        if (head.next != null) {
            head = head.next;
            head.prev = null;
        } else {
            head = null;
        }
    }

    // 5. Delete from End
    public void deleteFromTail() {
        if (head == null) return;

        if (head.next == null) {
            head = null;
            return;
        }

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        temp.prev.next = null;
    }

    // 6. Delete by Position
    public void deleteByPosition(int pos) {
        if (head == null) return;

        if (pos == 1) {
            deleteFromHead();
            return;
        }

        Node temp = head;

        for (int i = 1; i < pos && temp != null; i++) {
            temp = temp.next;
        }

        if (temp == null) return;

        if (temp.next != null) {
            temp.next.prev = temp.prev;
        }

        if (temp.prev != null) {
            temp.prev.next = temp.next;
        }
    }

    // 7. Delete by Value
    public void deleteByValue(int value) {
        if (head == null) return;

        Node temp = head;

        while (temp != null && temp.data != value) {
            temp = temp.next;
        }

        if (temp == null) return;

        if (temp == head) {
            deleteFromHead();
            return;
        }

        if (temp.next != null) {
            temp.next.prev = temp.prev;
        }

        if (temp.prev != null) {
            temp.prev.next = temp.next;
        }
    }

    // 8. Display Forward
    public void displayForward() {
        Node temp = head;

        while (temp != null) {
            System.out.print(temp.data + " ⇄ ");
            temp = temp.next;
        }

        System.out.println("NULL");
    }

    // 9. Display Backward
    public void displayBackward() {
        if (head == null) return;

        Node temp = head;

        while (temp.next != null) {
            temp = temp.next;
        }

        while (temp != null) {
            System.out.print(temp.data + " ⇄ ");
            temp = temp.prev;
        }

        System.out.println("NULL");
    }

     // Convert Array to Doubly Linked List
    public static Node arrayToDLL(int arr[]) {
        if (arr.length == 0) return null;

        Node head = new Node(arr[0]);
        Node temp = head;

        for (int i = 1; i < arr.length; i++) {
            Node newNode = new Node(arr[i]);

            temp.next = newNode;
            newNode.prev = temp;

            temp = newNode;
        }

        return head;
    }

}

/* reversing a dll

bhaii isme legit printing ni sirf hme pura reverse krke dena h

singly toh easy h aati h
public void reverse() {
        Node prev = null;
        Node curr = head;

        while (curr != null) {
            Node next = curr.next; // store next

            curr.next = prev;      // reverse link

            prev = curr;           // move prev
            curr = next;           // move curr
        }

        head = prev;
    }

naive solution: ki stack me dalte rhoo phle traversal mee and then shuru se head se start kroww and then u can just change its val

  public void reverseUsingStack() {
        if (head == null) return;

        Stack<Integer> stack = new Stack<>();
        Node temp = head;

        // Step 1: Push all data
        while (temp != null) {
            stack.push(temp.data);
            temp = temp.next;
        }

        // Step 2: Replace data
        temp = head;
        while (temp != null) {
            temp.data = stack.pop();
            temp = temp.next;
        }
    }

    its tc: 0(2n) sc-0(n) 

one pass solution??:
swapping of links similar to apnaa singly ll logicc

// Reverse DLL using link swapping
    public void reverse() {
        Node temp = null;
        Node curr = head;

        while (curr != null) {
            // swap prev and next
            temp = curr.prev;
            curr.prev = curr.next;
            curr.next = temp;

            // move to next node (which is prev now)
            curr = curr.prev;
        }

        // update head
        if (temp != null) {
            head = temp.prev;   //very importanttt thingg to get the head 
        }
    }   


    aisa ni h ki prev hi store kroge tbhi ans aaega u can store next as well bss head update ka logic thoda sa tricky hojata h
    so u can just use this bhaii
    public void reverse() {
    Node curr = head;
    Node newHead = null;

    while (curr != null) {

        // store next
        Node nextNode = curr.next;

        // swap
        curr.next = curr.prev;
        curr.prev = nextNode;

        // update new head
        newHead = curr;

        // move forward
        curr = nextNode;
    }

    head = newHead;
}

prev isliee liee bss ki head update easy hojataa hmaraa thatss itt 

so tc: 0(n) and sc:0(1) thtatsss itt
 */


/* add 2 numbers in linked list:
bhaiii l1 and l2 die honge u just have to reverse them find their sum and give results in reverse order for eg:
2->4-> 6 and 3->8->7 inka reverse add hoga 1425 so reverse 5->2->4->1 this will be our answer

itna mushkil h ni bhaiii seedha seedha add h and jo carry h usko next me krna h : this reverse thing is eventually making question more easyy
 
eg 2 for dry run: 3->5 and 4->5->9->9

ek btt dhyaan rkhowww jb b new list bananiii ho always try to start with dummy nodee it makes implementation much easier 

tc:0(max n1,n2) and sc:0(max (n1,n2))

so seedha yehi implement krowww ek dummy node lelo and curr for traversing and apna t1 and t2 list ke head llo and carry int: brr brr sum calculate kroww and daldo new node me nd linking krdoww thats ittt
 */

class ListNode {
    int val;
    ListNode next;

    ListNode(int val) {
        this.val = val;
        this.next = null;
    }
}

class AddtwoNumbers {

    public static ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode dummy = new ListNode(0); // dummy node
        ListNode current = dummy;
        int carry = 0;

        while (l1 != null || l2 != null || carry != 0) {

            int sum = carry;

            if (l1 != null) {
                sum += l1.val;
                l1 = l1.next;
            }

            if (l2 != null) {
                sum += l2.val;
                l2 = l2.next;
            }

            carry = sum / 10;              // carry
            current.next = new ListNode(sum % 10); // digit
            current = current.next;
        }

        return dummy.next;
    }}

/* odd - even linked list
list derkhi h 1,3,4,2,5,6 isme se odd numbers ke nodes ko ek sath rkhna h pehle 1,4,5,3,2,6 aisaa aana chahiee

naive solution: link change krne ki jagahh sirf data change krdoo ki phle head se nextnext p traverse kroo and array me store krloww and vse hi apna even traverse kroww and array me store krdow
                after u have stored in array just head se traverse kroww and krte jao storeee and data change
 */