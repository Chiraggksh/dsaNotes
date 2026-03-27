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

/* remove nth node from end of linked list

bhaii sbse basic brute way kyaa hoskta h ki bcc linked list lo and uski length nikaal lo -> and then n-k krdoo and firr normal remove that position vala code krr skte h hum thatss itt simplee 

class Solution {

    public int size(ListNode head){
        ListNode temp=head;
        int sz=0;
        while(temp!=null){
            temp=temp.next;
            sz++;
        }
        return sz;
    }
    public ListNode removeNthFromEnd(ListNode head, int n) {
        int sz=size(head);
        if(sz==n){
            return head.next;
        }
        
        

        int idx=sz-n+1;

        ListNode temp=head;
        int count=1;
        while(temp!=null && count<idx-1){
            count++;
            temp=temp.next;
        }

        temp.next=temp.next.next;
        return head;
        


        
    }
}

ye hoga brute way iski tc: 0(2n len+len-n vse majorr toh) and sc:0(1) 

optimal : 0(n) to 0(1)??
bhaii genwinnn caseee kisne bola ki puri length nikaalne ki zrurtt h simple si baat h ek fast pointer lele and phle hi aage bdhade jitne steps kaatne h and then bdhane k baad slow start krr at head and apna fast and slow 1-1 step se bdhegee the moment u reach fast.next!=null
tu rukk jaegaa and check kregaa and isse ye hoga ki slow ke next vala vahi element hoga jisko delete krna h hence jldi miljaegaa element

so tc:0(n)
*/

class RemoventhNode {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode fast=head;
        int count=n;

        while(count>0){
            fast=fast.next;
            count--;
        }

        if(fast==null){return head.next;} //ye hogiii edge case ki head hi delete krne ko bole
        ListNode slow=head;
        
        while(fast.next!=null){
            fast=fast.next;
            slow=slow.next;
        }

        slow.next=slow.next.next;
        return head;

        


    }
}

/* Reversing a linked list (iterative and recursive)
 
how can we?
naive mee vahi ki data change krloww traverse krkee stack mee add and apnaa again traverse and change the data thats itt

public ListNode reverseList(ListNode head) {
        if (head == null) return null;

        Stack<Integer> stack = new Stack<>();
        ListNode temp = head;

        // Step 1: Push all values
        while (temp != null) {
            stack.push(temp.val);
            temp = temp.next;
        }

        // Step 2: Pop and overwrite
        temp = head;
        while (temp != null) {
            temp.val = stack.pop();
            temp = temp.next;
        }

        return head;
    }

    tc:0(2n) sc:0(n)

    so optimising space complexity: so play around with linksss 

    ek toh iterative way yee h ki usee this approach 3 pointer approach

     public ListNode reverseList(ListNode head) {
        ListNode curr=head;
        ListNode post;
        ListNode prev=null;

        while(curr!=null){
            post=curr.next;
            curr.next=prev;
            prev=curr;
            curr=post;
        }
        head=prev;
        
        return head;
    }

    tc: n and sc: 1

    yee tohhh thaa mere bhaii iterative wayy can u also find a recursive way? letss tryyy

    so tc:0(n) and sc:0(n) for recursive stack space thats itt
 */

   class Recursivereversing {
    public ListNode reverseList(ListNode head) {
        if(head==null || head.next==null){return head;}

        ListNode newHead=reverseList(head.next);
        ListNode front=head.next;
        front.next=head;
        head.next=null;

        return newHead;
        
    }
}

/* check if linked list is palindrome or nott?
extreme naive solution??

yehi bhaii ki ll di gyi h terko right so simple extra space usee krr and apne stack me daalta rehh and thenn again traverse and compare 

public boolean isPalindrome(ListNode head) {
        Stack<Integer> stack = new Stack<>();
        ListNode temp = head;

        // Step 1: Push all values
        while (temp != null) {
            stack.push(temp.val);
            temp = temp.next;
        }

        // Step 2: Compare while popping
        temp = head;
        while (temp != null) {
            if (temp.val != stack.pop()) {
                return false;
            }
            temp = temp.next;
        }

        return true;
    }

tc:0(2n) and sc:0(n)

so optimal way of not using sc:
so do some link changess okay dekhhh merpe linkedlist h toh merko check krna h ki palindrome h yaa ni toh mid se checkk krna h ki first half and second half equal h yaa ni and yee dkh ki second half me mjhe reverse krne pdenge links but how to reach midd??
so we can find by hare and tortoise methoddd(slow and fast pointers)

tc:0(n/2) for mid + 0(n/2) + 0(n/2) + 0(n/2);
so overall 0(2n)

sc; 0(1)

 */

class Palindrome {

    public ListNode reverseList(ListNode head) {
        if(head==null || head.next==null){return head;}

        ListNode newHead=reverseList(head.next);
        ListNode front=head.next;
        front.next=head;
        head.next=null;

        return newHead;
        
    }

    public ListNode findMid( ListNode head){
        ListNode slow=head;
        ListNode fast=head;

        while(fast.next!=null && fast.next.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        return slow;
    }

    public boolean isPalindrome(ListNode head) {
        ListNode mid=findMid(head);
        ListNode newHead=reverseList(mid.next);

        ListNode first=head;
        ListNode second=newHead;

        while(second!=null){
            if(first.val!=second.val){return false;}
            first=first.next;
            second=second.next;
        }
        reverseList(newHead);
        return true;
        
    }
}


/* adding 1 to linked list
terko ll di hui h ....you just need to add +1 to it do the changes and return head of the new linked list 

bhaii dekhh saaf seedhi baat h : tuu yaa toh easy q array vala logic lgalee addition mee yaa fir striver vala krleee same hi h
phle reverse kroww and carry 1 rkho: and add krte jao if 9 ni h toh usi time return krdo varnaa aage bdhte jao and add krte jaoo
if null hone ke baad b carry bachjata h toh reverse and then add node at first and return thats itt

so dono me hi tc:0(3n) and sc:0(1)

 */

class AddOne {

    // Reverse linked list
    public ListNode reverse(ListNode head) {
        ListNode prev = null;
        ListNode curr = head;

        while (curr != null) {
            ListNode nextTemp = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextTemp;
        }
        return prev;
    }

    // Add one to number
    public ListNode addOne(ListNode head) {
        head = reverse(head);
        
        ListNode temp=head;
        while(temp!=null){
            if(temp.val!=9){
                temp.val++;
                return reverse(head);
                
            }else{
                temp.val=0;
                temp=temp.next;
            }
        }
        
        if(temp==null){
            head= reverse(head);
            ListNode n=new ListNode(1);
            n.next=head;
            head=n;            
        }
        
        return head;
    }
}

//either this logic or ek orr dkhaa hmneee 
/*

public ListNode addOne(ListNode head) {
        // Step 1: Reverse
        head = reverse(head);

        ListNode curr = head;
        int carry = 1;

        // Step 2: Add 1
        while (curr != null) {
            int sum = curr.val + carry;
            curr.val = sum % 10;
            carry = sum / 10;

            if (carry == 0) break;

            if (curr.next == null && carry != 0) {
                curr.next = new ListNode(carry);
                carry = 0;
                break;
            }

            curr = curr.next;
        }

        // Step 3: Reverse back
        return reverse(head);
    }

ye logic bhhiii lgg sktaa h but optimal ni h yee what if reversing ni usee ho how will u use recursion in this?
 recursion se iski tc:0(n) and sc:0(n)
 thats it recursive ka ye fydaa h no tampering of data and things are done fast bs ye h space zyada leta h baaki iterative me iska ulta h
 
 */

class RecursiveAddOne {

    public int helper(ListNode head){
        if(head==null){
            return 1;
        }
        int n=helper(head.next);
        int sum=head.val+n;
        head.val=sum%10;
        return sum/10;
    }

    // Add one to number
    public ListNode addOne(ListNode head) {
        int carry=helper(head);
        if(carry==1){
            ListNode n=new ListNode(1);
            n.next=head;
            head=n;
        }
        return head;
    }
}