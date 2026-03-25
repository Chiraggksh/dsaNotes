package dsaNotes.LinkedList;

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
                after u have stored in array just head se traverse kroww and krte jao storeee and data change we can do thiss lets code it up

so solution is this and its time complexity is 0(2n) and sc:0(n)


class Solution {
    public ListNode oddEvenList(ListNode head) {

      //can also add check ki if head null or head.next==null : return head simplyy
        List<Integer> list=new ArrayList<>();
        ListNode temp=head;

        while(temp!=null && temp.next!=null){
            list.add(temp.val);
            temp=temp.next.next;
        }

        if(temp!=null){list.add(temp.val);}

        temp=head.next;

        while(temp!=null && temp.next!=null){
            list.add(temp.val);
            temp=temp.next.next;
        }

        if(temp!=null){
            list.add(temp.val);
        }

        temp=head;
        int i=0;
        while(temp!=null){
            temp.val=list.get(i++);
            temp=temp.next;
        }

        return head;
        
    }
}


now here comes optimal solution: ki extra space naa lgrii ho how can we? so we can do linkinggg

2 ptr leskte h even and odd and vo dono apni apni linking krege and at the end hum odd ko evenhead (jo memoise hoga) usse connect krr skte h and while loop ki condition as even is always on front of odd so we will have checks for even onlyy thats it 

tc:-0(n) vse to n/2*2 and apna sc:0(1)
 */

class OddEven {
    public ListNode oddEvenList(ListNode head) {
        if(head==null || head.next==null){return head;}
        ListNode odd=head;
        ListNode even=head.next;

        ListNode evenHead=even;

        while(even!=null && even.next!=null){
            odd.next=odd.next.next;
            even.next=even.next.next;

            odd=odd.next;
            even=even.next;
        }

        odd.next=evenHead;

        return head;


    }
}

/* sort ll of 0,1,2 
vahi same 0,1,2 ki ll h use sort krnaa h how cann wee?

brute force me naive kyaa hota h data replacement right toh hum seedha replace kregeee count0, count1, count2 vale method see

public static Node sortList(Node head) {
        int count0 = 0, count1 = 0, count2 = 0;

        Node temp = head;

        // Step 1: Count 0s, 1s, 2s
        while (temp != null) {
            if (temp.data == 0) count0++;
            else if (temp.data == 1) count1++;
            else count2++;
            temp = temp.next;
        }

        // Step 2: Overwrite values
        temp = head;

        while (temp != null) {
            if (count0 > 0) {
                temp.data = 0;
                count0--;
            } else if (count1 > 0) {
                temp.data = 1;
                count1--;
            } else {
                temp.data = 2;
                count2--;
            }
            temp = temp.next;
        }

        return head;
    }


tc:0(2n) and sc:0(1) 

optimal to 0(1) tc:

dkh if u are thinking ki dutch national flag lgegi to ni bhaii isme high-- ni ho paegaaa so what we thought was ki naive data replacement krliaa ab linking check krrte h so 
dummy lele zerohead, one head and twohead kiii -1 se initialise krww and apna traverse krowww from temp=head to aage tkk iff temp.data=1 h toh one.next=temp pe point kregaa

remember tjhe new node koi ni banani bss temp ka data point krta rehnaa chahieee so ese hi hum krte rhee and then zero point kregaaa oneHead.next p agar null ni h toh (signify arr me 1 element thaa) and vse hi one point krega two ke next ko thatsss itt 

public Node sortList(Node head) {
        if (head == null || head.next == null) return head;

        Node zeroHead = new Node(-1), zeroTail = zeroHead;
        Node oneHead = new Node(-1), oneTail = oneHead;
        Node twoHead = new Node(-1), twoTail = twoHead;

        Node temp = head;

        // Step 1: Distribute nodes
        while (temp != null) {
            if (temp.data == 0) {
                zeroTail.next = temp;
                zeroTail = temp;
            } else if (temp.data == 1) {
                oneTail.next = temp;
                oneTail = temp;
            } else {
                twoTail.next = temp;
                twoTail = temp;
            }
            temp = temp.next;
        }

        // Step 2: Connect lists
        // zero -> one -> two
        zeroTail.next = (oneHead.next != null) ? oneHead.next : twoHead.next;
        oneTail.next = twoHead.next;
        twoTail.next = null;

        return zeroHead.next;
    }

    tc: nearly 0(n) after this these are just linked changes and sc:0(1) thatss itt 
*/

