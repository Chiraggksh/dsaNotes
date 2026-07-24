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

tc:-0(n) as odd visits n/2 and even visits n/2 distance vse to n/2*2 and apna sc:0(1)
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

optimal : 0(2n) to 0(n)??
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
naive mee vahi ki data change krloww traverse krkee stack mee add (i could have used array list and usko reverse krke krr skta tha yaa fir last se loop start krdeta simplee) and apnaa again traverse and change the data thats itt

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
    this was just data change if question aae ki new linked list generate kroww toh i could have used this one:
    import java.util.Stack;

class Solution {
    public ListNode reverseList(ListNode head) {

        if(head == null) return null;

        Stack<ListNode> st = new Stack<>();

        ListNode temp = head;

        while(temp != null){
            st.push(temp);
            temp = temp.next;
        }

        ListNode newHead = st.pop();
        temp = newHead;

        while(!st.isEmpty()){
            temp.next = st.pop();
            temp = temp.next;
        }

        temp.next = null;

        return newHead;
    }
}

    so optimising space complexity: so play around with linksss 

    ek toh iterative way yee h ki usee this approach 3 pointer approach

     public ListNode reverseList(ListNode head) {
        if(head==null || head.next==null){return head;}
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

        while(fast.next!=null && fast.next.next!=null){ //ya fir same logic rkho phle jaisa and fast=head.next se initialise krlo upto youu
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

/* find the intersection point of y in linked list 


orr ek self approach: just reverse the lists and start from end if ni huii same then return null and jb tk same h tb tk traverse krega and prev null rhega aisaa kchh
broooooo this will faill good learning today : next ek hi ko pointt krr skta h phle question me next ek ko hi point krr rha tha but now jse hi tune reverse krdiaa ab next 2 ko point krra h are bhomsdi tune pura structure hi change krdiaa hence it is not that worth it

ki 2 linked list h tjhe btana h are they colliding and whats their first intersection node vo return krdo vrna null return krdo

dekh basic way kya hoga 2 ll h na: ek ko hashmap me store krlo (not values but whole nodes) firr apna dusra traverse kroww and check kroww ki jse hi equal aajata h then return simplee
0(n1*map jitna time lera h) + 0(n2*map jitna lera h timee) so overall n1+n2  andd sc:0(n1) depending on which ll u storing

public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        HashSet<ListNode> set = new HashSet<>();

        // Step 1: store nodes of list A
        ListNode temp = headA;
        while (temp != null) {
            set.add(temp);
            temp = temp.next;
        }

        // Step 2: check nodes of list B
        temp = headB;
        while (temp != null) {
            if (set.contains(temp)) {
                return temp; // intersection found
            }
            temp = temp.next;
        }

        return null; // no intersection
    }

optimise to reduce sc?

aisaa krloww na ki 2 list h bhaiii hme same level se start krna h tohh size nikaal lo and usko utna + krdoww jitna vo difference h max ko
then start and jb aajaegeee same then return kra skte ho 

0(n1+n2) for length d=0(n2-n1) and then 0(n1) so overal 0(n1+2n2) and sc:0(1)

class Solution {

    // Function to calculate length
    public int getLength(ListNode head) {
        int len = 0;
        while (head != null) {
            len++;
            head = head.next;
        }
        return len;
    }

    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {

        int lenA = getLength(headA);
        int lenB = getLength(headB);

        ListNode a = headA;
        ListNode b = headB;

        // Step 1: move pointer of longer list
        if (lenA > lenB) {
            int diff = lenA - lenB;
            while (diff-- > 0) {
                a = a.next;
            }
        } else {
            int diff = lenB - lenA;
            while (diff-- > 0) {
                b = b.next;
            }
        }

        // Step 2: move both together
        while (a != null && b != null) {
            if (a == b) {
                return a; // intersection
            }
            a = a.next;
            b = b.next;
        }

        return null; // no intersection
    }
}

optimal approach?

dekhh temp 1 and temp 2 start krr and jse hi temp null phochne vala hota h toh take it to other opposite head and ese hi temp 2 ko krrta rehh and jse hi same level p ajaegee ese and keep on doing this 
and if same length toh collide krr jaegee simplee so iski tc: 



proof of this collision??
bhaii dekh saaf seedhi btt h t1 and t2 me diff soch jse 2 ka ho and t1 aage ho toh jse hi t1 null p phochega meeans hmara t2 2 steps piche h right
so m t1 ko dusre head p bhjdeta hu taaki jb tk t2 null tk aara h vo coverup krlee and apnaa dono same level p aajae so jb tk t2 null p aega hmara t1 extra step cover kr chukaa hogaa dusri list kaa thats the main approach

tc: 0(n1+n2) so m kehskta hu temp hmaraa dono list traverse krega so sorted and sc:0(1)
 */

/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
class Intersection {
    public ListNode getIntersectionNode(ListNode headA, ListNode headB) {
        ListNode t1=headA;
        ListNode t2=headB;

        while(t1!=t2){
            if(t1.next==null && t2.next==null){
                return null;
            }
            else if(t1.next==null){
                t1=headB;
                t2=t2.next;

            }
            else if(t2.next==null){
                t2=headA;
                t1=t1.next; //ye isliee ki else condition mee merko specifically btanaa pdegaa ki kya krr rha hu mein
            }
            else{
            t1=t1.next;
            t2=t2.next;}
        }

        return t1;
        
    }
}

/* middle of the linked list
ki middle btana h ll kaaa if odd h jse 5 toh dedo 3 and if even h jse 6 toh second mid dedoo

naive solution: length nikaalke n/2+1 yee krr skte h hummm 

 public ListNode middleNode(ListNode head) {
        // Step 1: Find length
        int len = 0;
        ListNode temp = head;

        while (temp != null) {
            len++;
            temp = temp.next;
        }

        // Step 2: Move to middle
        int mid = (len / 2)+1;
        temp = head;

        for (int i = 0; i < mid-1; i++) {
            temp = temp.next;
        }

        return temp;
    }

    isse tc: 0(n+n/2) and sc:0(1)


    or tortoise and hare method:

    public ListNode middleNode(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;        // move 1 step
            fast = fast.next.next;   // move 2 steps
        }

        return slow;
    }

    o(n/2) tc hogii bhaii iski and sc:0(1) thats itt
 */

/* detecting loop or cycle in ll

dekhh loop kse krr skte h ki bhaii agar m bss yee dkhluu ki haa ye node visited h ek brrr to pta lgjaegaaa kii ye to loop bngyaa so what we will do is hashmap me store krloww and then keep on checking thats it
o(n) tc and sc:0(n) lgegi in worst case 

 public boolean hasCycle(ListNode head) {
        HashSet<ListNode> set = new HashSet<>();

        ListNode temp = head;

        while (temp != null) {
            // If already visited → cycle
            if (set.contains(temp)) {
                return true;
            }

            set.add(temp);
            temp = temp.next;
        }

        return false; // no cycle
    }
how to optimse to 0(1) sc?
so again use tortoise and hare method

public boolean hasCycle(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        while (fast != null && fast.next != null) {
            slow = slow.next;         // 1 step
            fast = fast.next.next;    // 2 steps

            if (slow == fast) {
                return true; // cycle detected
            }
        }

        return false; // no cycle
    }

    tc: 0(n) chlegaa worst casee meee and sc:0(1) thats itt


    intuition?
    ki bhaii middle wale me to smjhgya ki sloww half hi rastaa pura krr paaya hogaa but ismee ksee so what u do is 
    dekhhh jse hi loop start horii h naa vahaa dkh distance between fast and slow it would be d (not bw slow and fast distance im talking about fast and slow)
    toh basically kyaa horha h fast slow ki trf +2 distance se bdh rha h and slow fast se +1 distance se door hora h so net reduction in distance happening is +1 so we can say ki abhi agar distance 5 bcha h kbhi naa jake to 4 hoga then 3,2,1,0 and they will meet eventually
    so this was the whole intuition

 */

/* finding length of the loop
bhaiii vahi same approaches hongii phle hashing krr and then tortoise hare method se krke dkhh

if hashing ki baat kre hum to bhaiii  jo logic tu schra h ki map.value hum if 1 h to count++ krdeege and 2 hogi to break krdege isse tu bhtt zyada nodes me ghumta end up hojaegaaa
so better yee krr ki timer lgaalee and timer 1 and 2 nd 3 and store in map
and jse hi map me aajae toh tuu minus krke deskta h new timer - old timer thats itt length nikalke aajaegii

tc:0(n * 2*n depending on which map u using)
nd sc:0(n) hogi 

public int lengthOfLoop(ListNode head) {
        HashMap<ListNode, Integer> map = new HashMap<>();

        ListNode temp = head;
        int timer = 0;

        while (temp != null) {
            // If node already visited → cycle found
            if (map.containsKey(temp)) {
                return timer - map.get(temp);
            }

            map.put(temp, timer);
            timer++;
            temp = temp.next;
        }

        return 0; // no cycle
    }

to reduce space comp we use optimised approach
vahi bhaii detect toh krdengee hum iss method seee if loop hoga so how to check length ?
saaf seedhi btt h bhaii mere aram se jse hi equal hojaege means agar m koi bhi pointer run krugaa noww: orr jb tk slow k brabr ni hojata utna counter ++ krte jao end me length nikal aeggiii

 public int lengthOfLoop(ListNode head) {
        ListNode slow = head;
        ListNode fast = head;

        // Step 1: Detect cycle
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) {
                // Step 2: Count cycle length
                int count = 1;
                ListNode temp = slow.next;

                while (temp != slow) {
                    count++;
                    temp = temp.next;
                }

                return count;
            }
        }

        return 0; // No cycle
    }

so tc: 0(n + k) no of nodes in loop kehskte h humm
 */

/* starting point of loop
bhaii simple si baat h jse usme naive solution tha vse hi ismee hashing concept se automatically starting node milega terkoo if set.contains(temp) then seedha return temp thats it
isse tc: 0(n) and sc:0(n) 
public static ListNode detectCycleStart(ListNode head) {
        HashSet<ListNode> set = new HashSet<>();

        ListNode current = head;

        while (current != null) {
            // If node already exists → loop start found
            if (set.contains(current)) {
                return current;
            }

            set.add(current);
            current = current.next;
        }

        // No loop
        return null;
    }
 yesss likee thiss

 now optimal to reduce sc??
 tortoise and hare algoo

 bhai saaf seedhi btt h we know detection when slow==fast .........uske baad ka logic yee h ki slow ya fast ko head se start kroww and dono ko ek ek krke bdhaoo -- they are guaranteed to meet at a specific point and jis point prr vo milege na bhaii
 vahi hmara strting point hoga loop ka 

 public static ListNode detectCycleStart(ListNode head) {
        if (head == null || head.next == null) return null;

        ListNode slow = head;
        ListNode fast = head;

        // Step 1: Detect loop
        while (fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;

            if (slow == fast) { // loop detected
                
                // Step 2: Find starting point
                slow = head;

                while (slow != fast) {
                    slow = slow.next;
                    fast = fast.next;
                }

                return slow; // starting node of loop
            }
        }

        return null; // no loop
    }

this is the code:
now, proof ki baat krlein? ki how u can be so sure ki aisa krkee tera meet bhi hoga and jahaa meet hoga vo starting point hi hogaa
so lets startt


dekh bhaii we start from head to starting pt : hum ye kehte h ki agar slow ne itna distance cover kia h which is l1 toh fast ne distance kitna kia hga? 2*l1 okayy donee
means dist be slow and fast at the moment of slow reaching starting node is of l1 okayyy sorted
now think ki jb hm uska proof krre the we assumed the distance between fast and slow to be d? right so kya hum kehskte h ki bhaiii whole length of our loop now is l1+ d
abb jsee hi hum apne collision pointt prr aae h means slow collision point prr aane ke lie after this moment or even from starting +1 distance se chlra h

so we can say to reach together slow covers d step and fast covers 2d step (bhai d distance jo h usko to cover krogee hi naa fast +2 se bhaag rha h slow +1 se bhaag rha h so overall +1 ka net) where they meet which is collision point noww (net distance covered is d)
we knww ki abb distance bcha h to reach starting point from this is l1 right? and l1 toh distance bw head and starting bhi h
so hum dono ptr chlate h and jse hi vo milege vahi hmara starting point hogaa simplee donee and dusted huihuihui


tc:  o(n+ length of loop kehskte h somewhere around this )

 */

/* deleting middle node of ll
so bhaii bestt ye h ki middle se pehlee node tk phochoo uske baad dkhoo jo krna h 

naive brute: find length and then reach n/2 and likee u can do thia 

public ListNode deleteMiddle(ListNode head) {
        // Edge case: only one node
        if (head == null || head.next == null) {
            return null;
        }

        // Step 1: Find length
        int len = 0;
        ListNode temp = head;

        while (temp != null) {
            len++;
            temp = temp.next;
        }

        // Step 2: Find (mid - 1)
        int mid = len / 2;
        temp = head;

        for (int i = 0; i < mid - 1; i++) {
            temp = temp.next;
        }

        // Step 3: Delete middle node
        temp.next = temp.next.next;

        return head;
    }

so tc: 0(n+n/2) so this is 2 pass solution

now 1 passs sol:
public ListNode deleteMiddle(ListNode head) {
        // Edge case
        if (head == null || head.next == null) {
            return null;
        }

        ListNode slow = head;
        ListNode fast = head;
        ListNode prev = null; //or u can skip a step and do fast.next.next before loop taki slow ek step piche ho

        // Find middle
        while (fast != null && fast.next != null) {
            prev = slow;
            slow = slow.next;
            fast = fast.next.next;
        }

        // Delete middle
        prev.next = slow.next;

        return head;
    }

    tc: 0(n/2) and sc:0(1)
 */

/* sorting a linked list 

3,4,2,1,5 h isko 1,2,3,4,5 mw convert krke head dena h 

yrr saaf seedhi btt h mjhe toh bss yehi change krna h naa data replacement kse krr skte h simple ll se array me daldo elements and then uspe sorting algo lgao and then data replace krdo simple 

public ListNode sortList(ListNode head) {
        // Step 1: Store values in ArrayList
        ArrayList<Integer> list = new ArrayList<>();
        ListNode temp = head;

        while (temp != null) {
            list.add(temp.val);
            temp = temp.next;
        }

        // Step 2: Sort the list
        Collections.sort(list);

        // Step 3: Put values back into linked list
        temp = head;
        int i = 0;

        while (temp != null) {
            temp.val = list.get(i++);
            temp = temp.next;
        }

        return head;
    } simple thiss : tc: 0(n+nlogn+n) sc:0(n)


so interviewer wants ki tu extra space naa lera ho so what u will do?
lets try linking thing and we can use by merge sort as recursion lgaa tha

so tc: 0(log n to hga hi hoga as recursion tree and then n + n/2 for merge and mid) so logn * (n+n/2) would be our tc 
sc:0(1) thatss itt 
 */

class SortList {

    public ListNode findMid(ListNode head){
        if(head==null || head.next==null){
            return head;
        }
        ListNode slow=head;
        ListNode fast=head.next; //ye bhi ek good approach h taki odd vala toh normal hi kaam kre and even vle me hmara midd left one m1 niklraa ho good approach

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }

        return slow;
    }

    public ListNode sortList(ListNode head) {
        if(head==null || head.next==null){return head;}
        ListNode mid= findMid(head);
        ListNode curr=mid.next; //ye na pehle store krle and phle hi null krde kyuki agar recursive call chlane ke baad null krega to fyda kya hua infinite looping me to fsjaegaa naa hence keep in mind about this 
        mid.next=null;
        ListNode left=sortList(head);
        ListNode right= sortList(curr);
        

        return merge(left,right);    
    }

    public ListNode merge(ListNode left, ListNode right){
        ListNode dummy=new ListNode(0);
        ListNode temp=dummy;

        while(left!=null && right!=null){
            if(left.val<=right.val){
                temp.next=left;
                left=left.next;

            }else{
                temp.next=right;
                right=right.next;
            }

            temp=temp.next;
        }

        temp.next=(left!=null)? left:right;
        return dummy.next;
    }
}

/* merge 2 sorted linked list

extreme naive solution kya hoskta h?
vahi ki sbhi elements array me store krow and then sort and then data replacement kinda 

public static ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        ArrayList<Integer> list = new ArrayList<>();

        // Step 1: store elements of l1
        while (l1 != null) {
            list.add(l1.val);
            l1 = l1.next;
        }

        // Step 2: store elements of l2
        while (l2 != null) {
            list.add(l2.val);
            l2 = l2.next;
        }

        // Step 3: sort the list
        Collections.sort(list);

        // Step 4: create new sorted linked list
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;

        for (int num : list) {
            temp.next = new ListNode(num);
            temp = temp.next;
        }

        return dummy.next;
    }
    0(n1+n2+n1+n2+ NlogN for sorting) and sc:0(N+N for array and list ) N=n1+n2

    but optimal way me na extra space lgega and naa tc lgegii bhaii good approach just do linking
    0(n1+n2) and sc:0(1) thats itt 


    public static ListNode mergeTwoLists(ListNode l1, ListNode l2) {
        // Dummy node to simplify handling
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;

        // Traverse both lists
        while (l1 != null && l2 != null) {
            if (l1.val <= l2.val) {
                temp.next = l1;
                l1 = l1.next;
            } else {
                temp.next = l2;
                l2 = l2.next;
            }
            temp = temp.next;
        }

        // Attach remaining elements
        if (l1 != null) {
            temp.next = l1;
        } else {
            temp.next = l2;
        }

        return dummy.next;
    }

 */

/* merge k sorted lists 
  
naive approach vahi normal bhaiii like flatten : array me dalde and sort and then change data
public ListNode mergeKLists(ListNode[] lists) {
        ArrayList<Integer> arr = new ArrayList<>();

        // Step 1: Collect all values
        for (ListNode head : lists) {
            while (head != null) {
                arr.add(head.val);
                head = head.next;
            }
        }

        // Step 2: Sort
        Collections.sort(arr);

        // Step 3: Create new sorted linked list
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;

        for (int val : arr) {
            temp.next = new ListNode(val);
            temp = temp.next;
        }

        return dummy.next;
    }

    tc: 0(n*k + MlogM + M) where M=n*k
    sc:0(2M) hogiii

    optimisation?
    dekh either u can use recursion or you can just use normal iteration:

    head=arr[0]
    for(i=1 to n){
      head=merge(head,list[i])
    }

    return head;

    tc: for eg list sizes h n1,n2,n3,n4 --> so first me hga merge me n1+n2 then n1+n2+n3....n1+n2+n3+n4 etc and age age chlta jaegaa
    so lets assume same length n so 2n+3n+4n etcc.....n(1+2+3...k) ---> n * k(k+1)/2 * 
    sc:0(1) 

    tc is in power of cubes so more optimisation?
    are beshht approach bhaii mereee pq me daldee ek ek krkee sari listt ke head and usme se niklega minimum and dummy se next me bnadee  and then ese hi add krta jaa tera add hota jaega

    public ListNode mergeKLists(ListNode[] lists) {
        if (lists == null || lists.length == 0) return null;

        // Min Heap
        PriorityQueue<ListNode> pq = new PriorityQueue<>(
            (a, b) -> a.val - b.val
        );

        // Step 1: Add first node of each list
        for (ListNode head : lists) {
            if (head != null) {
                pq.add(head);
            }
        }

        // Dummy node for result
        ListNode dummy = new ListNode(-1);
        ListNode temp = dummy;

        // Step 2: Process heap
        while (!pq.isEmpty()) {
            ListNode smallest = pq.poll();

            temp.next = smallest;
            temp = temp.next;

            // Push next node of extracted element
            if (smallest.next != null) {
                pq.add(smallest.next);
            }
        }

        return dummy.next;
    } this would be our approach

    tc:0(k*logk) for adding to priority queue and then next k*n total elements so k*n*logk
    sc:0(k)

    it now comes to square so it is optimiseddd huihuihui

 */

/* swap nodes in linked list 

class Solution {
    public ListNode swapPairs(ListNode head) {
        if(head==null || head.next==null){return head;}
        ListNode third=swapPairs(head.next.next);
        ListNode temp=head;
        head=temp.next;
        head.next=temp;
        temp.next=third;

        return head;

        
    }
}

by recursion
 */

/* lc 25 reverse nodes in k group

question thoda sa chatpata tha butt we are cheeta...normal logic bhaii yahi h ki reverse logic u knoww ....just find kth node uska next store krke null krdo and then reverse and then prev rkho for previous list se linking and next rkho for going to next
thats itt
and head if new h to update krdoww thats itt


class Solution {

    public ListNode findkthNode(ListNode temp,int k){
        while(k-->1){
            if(temp==null) return null;
            temp=temp.next;
            
        }
        return temp;
    }

    public ListNode reverseList(ListNode head){
        if(head==null || head.next==null) return head;
        ListNode curr=head;
        ListNode prev=null;
        ListNode post;

        while(curr!=null){
            post=curr.next;
            curr.next=prev;
            prev=curr;
            curr=post;
        }
        return prev;
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp=head;
        ListNode prev=null;

        while(temp!=null){
            ListNode kNode=findkthNode(temp,k);
            if(kNode==null){
                prev.next=temp;
                break;
            }
            ListNode post=kNode.next;
            kNode.next=null;
            ListNode newHead=reverseList(temp);
            if(temp==head) head=newHead;
            if(prev!=null) prev.next=newHead;
            prev=temp;
            temp=post;

        }

        return head;
        
    }
}

thats the approaach
 */