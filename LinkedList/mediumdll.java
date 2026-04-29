package dsaNotes.LinkedList;

/* delete all occurences of a key in dll
bhaii key di jaegi usko delete krna h jse 10,4,10,10,6,10 and key=10 so ans is 4,6

vahi brother jo normal logic tu schrha h bss ek edge case dhyaan rkhio ki jb head ko delete krna hoe jb temp head ke braabrr ajaeee terko head bhi maintain rkhna pdega
public static Node deleteAllOccurrences(Node head, int key) {
        Node curr = head;

        while (curr != null) {

            // If key found
            if (curr.data == key) {

                // If node to be deleted is head
                if (curr == head) {
                    head = curr.next;
                }

                // Change next pointer of previous node
                if (curr.prev != null) {
                    curr.prev.next = curr.next;
                }

                // Change prev pointer of next node
                if (curr.next != null) {
                    curr.next.prev = curr.prev;
                }
            }

            curr = curr.next;
        }

        return head;
    }

    0(n) and sc:0(1)

 */

/* Find pairs with given sum in dll
terko sorted dll di gyi h with head ur work is to find pairs with sum

vahi 2 sum ki trhh h bhaii yeee so simplee bss ek cheez dhyaan rkhnaa ki jse hi sum>k hone lge tbhi hi break krdo kyuki aage kbhi ni paegaaa 

 public static List<List<Integer>> findPairs(Node head, int target) {
        List<List<Integer>> result = new ArrayList<>();

        Node curr = head;

        while (curr != null) {
            Node temp = curr.next;

            while (temp != null && curr.data+temp.data<=target) { //optimisation edge case 
                if (curr.data + temp.data == target) {
                    List<Integer> pair = new ArrayList<>();
                    pair.add(curr.data);
                    pair.add(temp.data);
                    result.add(pair);
                }
                temp = temp.next;
            }

            curr = curr.next;
        }

        return result;
    }
        tc:0(n^2) and sc:0(1)
for optimisation? :
tc:0(2n for going to tail and then 2 ptr) and sc:0(1)


    public static List<List<Integer>> findPairs(Node head, int target) {
        List<List<Integer>> result = new ArrayList<>();

        if (head == null) return result;

        // Step 1: Find tail
        Node tail = head;
        while (tail.next != null) {
            tail = tail.next;
        }

        Node left = head;
        Node right = tail;

        // Step 2: Two pointer approach
        while (left != right && right.next != left) { //2nd check is optional striver used while left.val<right.val

            int sum = left.data + right.data;

            if (sum == target) {
                result.add(Arrays.asList(left.data, right.data));
                left = left.next;
                right = right.prev;
            } 
            else if (sum < target) {
                left = left.next;
            } 
            else {
                right = right.prev;
            }
        }

        return result;
    }
this should be my ans

 */

/* Remove duplicates from a sorted DLL
 simple duplicates htane h so sorted 

 ye code lgado and dikhne me lgra hoga 2 loop h toh n^2 but basically it is 0(n) and sc:0(1)


 public static Node removeDuplicates(Node head) {
        if (head == null) return head;

        Node curr = head;

        while (curr != null && curr.next!=null) {

            ListNode post=curr.next;

            // inner loop to remove all duplicates of curr
            while (post != null && curr.data == post.data) {
                post=post.next;
            }
            curr.next=post;
            if(post!=null){post.prev=curr;}


            curr = curr.next;
        }

        return head;
    }
 */


/* reverse ll in group of given size k
bhai list derkhi h terko eg size 3 dia h toh 3 -3 subgroups ko reverse krke dena h

eg: 1,2,3,4,5,6,7,8,9 --> and k =3 --> 3,2,1,6,5,4,9,8,7 aisa kch and exactly size 3 hona chahie if 1,2 hote h to jaisa h vse hi rhenddoo bss

good approach and intuition for this simple si baat h bhaii mere start with temp= head and then kth node check krlee
agar kth node null hota h toh (bdd me dkhio)-> simple si btt h prev.next=temp krdoww
if nhi hota toh post preserve, k.next=null, reverse(temp), prev.next=newHead and prev store and then temp.next krte jaooo thats ittt

lets code it up self 
tc: 0(n+n) : 2n and sc:0(1)
*/

class ReverseKGroups {

    public ListNode findKNode(ListNode temp, int k){
        ListNode t2=temp;
        int count=1;
        while(t2!=null && count!=k){
            count++;
            t2=t2.next;
        }

        return t2;
    }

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
        return prev;
    }

    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp=head;
        ListNode prev=null;

        while(temp!=null){
            ListNode kNode=findKNode(temp,k);
            if(kNode==null){
                if(prev!=null) {prev.next=temp;}
                break;

            }
            ListNode post=kNode.next;
            kNode.next=null;
            ListNode newHead=reverseList(temp);
            if(temp==head){head=newHead;}
            if(prev!=null){
                prev.next=newHead;
            }
            prev=temp;
            temp=post;

        }
        return head;


        
    }
}

/* Rotate a linked list
simple h bhaii jse arrays me rotate kiaa tha vse hi : 1,2,3,4,5 bnjaegaa 5,1,2,3,4 and then it will turn to 4,5,1,2,3 thats itt

bhaii bht beshht approach seedha length nikaal lo and tail ko pehle end p phocha do: isse ye hoga ki length se m larger values ko chota krr pauga and detect krr pauga and apna tail ka end to head ko hi point krega na in any case so fuck it and do itt
and then apna araam se size-k element p jake uska next null krdo and head update krdoww thats itt good approach 

tc: 0(n+n worst ) sc:0(1)
 */


class Rotate {
    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null){return head;}
        ListNode temp=head;
        int size=1;
        while(temp.next!=null){
            temp=temp.next;
            size++;
        }

        k=k%size;
        int idx=size-k;
        if(idx==0){return head;}
        temp.next=head;
        ListNode temp2=head;
        

        while(temp2!=null && idx>1){
            temp2=temp2.next;
            idx--;
        }
        head=temp2.next;
        temp2.next=null;
        return head;
        
    }
}

/* Flattening of linked list 
okayy so bhaii ye vlaa question has different config of linked list : dkhh terko list di hui h but uske sath ek next pointer h like normal
but also has child pointer downwards in sorted order: so hrr node ka child and next h tera kaam h ki flatten krna h into 1 vertical list me convert and sorted way me jse 1,2,3,4,5.... and so on child se connected ho
aisa kchh so how will you

extreme naive approach?
yahi ki bhaii traverse krr : head se start , ek t2 leke sare child traverse krr and array me dalde and then next krta rehh and ese hi traverse krr and then sort it

public Node flatten(Node root) {
        if (root == null) return null;

        ArrayList<Integer> list = new ArrayList<>();

        // Step 1: Traverse and collect all nodes
        Node curr = root;
        while (curr != null) {
            Node temp = curr;
            while (temp != null) {
                list.add(temp.data);
                temp = temp.bottom;
            }
            curr = curr.next;
        }

        // Step 2: Sort the values
        Collections.sort(list);

        // Step 3: Create new flattened list using bottom pointers
        Node dummy = new Node(-1);
        Node temp = dummy;

        for (int val : list) {
            temp.bottom = new Node(val);
            temp = temp.bottom;
        }

        return dummy.bottom;
    } 
        iski tc: 0(all the elements + n logn + all elements) and sc:0(all elements*2) for arr and linked list


optimal approach?
we can think of using the property of sorting and also ki space kyu lena extra we can just do linking 

bhaii normal si baat dkhh hrr node ka child element h and next h so lets just think for 2 lists
kyaa ye blkl same ni hgya? ki merging of 2 lists bss next ki jagah child agyaa simplee so bss dono ko compare krta krtaa dalte jaoo

2 list ka code kse hoskta h
t1=head1 and t2=head2, dummy(next and child null) and curr
while(t1!=null && t2!=null){
   if(t1.val choti)--> curr.child=t1, t1=t1.child
   else ---> curr.child=t2 and t2=t2.child
   and ese hi krte jaoo
at end we can just add curr.next= t1 || t2 jo bhi null ni ho and return dummy.next and dhyaan rkhnaa uska curr ka next null rehna chahiee

thats it now solve this for multiple lists 

}

now for multiple lists we can use recursion no? ki last 2 merge hoke aegii then ese ese 2-2 krte krte pura krrdegaaaa

public Node merge(Node a, Node b) {
    Node dummy = new Node(-1);
    Node temp = dummy;

    while (a != null && b != null) {
        if (a.data < b.data) {
            temp.bottom = a;
            a = a.bottom;
        } else {
            temp.bottom = b;
            b = b.bottom;
        }
        temp = temp.bottom;
        temp.next = null; // important
    }

    // attach remaining nodes
    if (a != null) temp.bottom = a;
    else temp.bottom = b;

    return dummy.bottom;
}

 public Node flatten(Node root) {
        // base case
        if (root == null || root.next == null) return root;

        // flatten the right side first
        root.next = flatten(root.next);

        // merge current list with flattened right
        root = merge(root, root.next);

        return root;
    }

    aisa kch isse iski tc: 0(n* merge ka time (n1+n2)) --> N * 0(2m)
    sc: recursive stack space 0(n)
 */
 
/* Clone a linked list with random and next pointers 

    bhaii sunn agar normal list hoti to usko clone krna easy tha ki mkc while temp!=null ye aage bdhta jaega and dummy node se next next krke new node bnti jaegi thats itt
    but isme random pointer bhi h so m aisa ni krr skta ki new node bnau and next next krta jau bcz who knows random ptr h kahaa and kisko point krr rha h
    vo node abhi tkk to bni hi ni toh point kse krega janaab islie think wiselyy

    so lets solve this in much good format: u can just have listnode created for everything and isse issue ni aega orr na in sbko real and copied ko hashmap me store krleee taki tu address jaan pae and link krr pae

    public Node copyRandomList(Node head) {
        if (head == null) return null;

        HashMap<Node, Node> map = new HashMap<>();

        // Step 1: Create all nodes and store mapping
        Node curr = head;
        while (curr != null) {
            map.put(curr, new Node(curr.val));
            curr = curr.next;
        }

        // Step 2: Assign next and random pointers
        curr = head;
        while (curr != null) {
            Node copyNode = map.get(curr);

            copyNode.next = map.get(curr.next);     // next mapping
            copyNode.random = map.get(curr.random); // random mapping

            curr = curr.next;
        }

        return map.get(head);
    } this will be myy approach

    tc:0(2n)
    sc:0(n) for hashmap + 0(n) and required

    to optimise if not required hashmap?
    toh hum kahaa store krr skte h 

    so optimisation ki hme store toh krna h hi toh kyu naa uss temp ke next me hi store krlu isse merko pta h vo node next me h and kaam bnjaegaaa
    okayy now jse hi ye bngyaa h linking abhi m next ki ni sochuga pehle random krletaa hu adress me jse hi random h toh next mee htadetaa hu 
    so adding random: and last me hum next ki linking krege and jo jo links bnae the unko htadenge taki jaisa thaa vaisa hi rhee koi bt naa ho

    so tc: 0(3n) sc:0(n) bss creating new list thatss it
*/


// Definition for a Node.
class Node {
    int val;
    Node next;
    Node random;

    public Node(int val) {
        this.val = val;
        this.next = null;
        this.random = null;
    }
}




class CopyList {
    public Node copyRandomList(Node head) {
        Node temp=head;
        while(temp!=null){
            Node n=new Node(temp.val);
            n.next=temp.next;
            temp.next=n;
            temp=temp.next.next;
        }

        temp=head;
        while(temp!=null){
            temp.next.random=(temp.random==null)? null : temp.random.next;
            temp=temp.next.next;
        }

        temp=head;
        Node dummy=new Node(-1);
        Node res=dummy;

        while(temp!=null){
            res.next=temp.next;
            temp.next=temp.next.next;

            res=res.next;
            temp=temp.next;
        }

        return dummy.next;
        
    }
}

/* designing a browser history
lc: 1472 ek cheez pakki h doubly ll lgegaaaa
so what best can we do

class BrowserHistory {
    class Node{
        String data;
        Node next;
        Node prev;

        public Node(String data){
            this.data=data;
            this.next=null;
            this.prev=null;
        }
    }
    Node curr;

    public BrowserHistory(String homepage) {
        Node n=new Node(homepage);
        curr=n;   
    }
    
    public void visit(String url) {
        Node n=new Node(url);
        n.prev=curr;
        curr.next=n;

        curr=curr.next;
        
    }
    
    public String back(int steps) {
        
        while(curr.prev!=null && steps>0){
            curr=curr.prev;
            steps--;
        }

        return curr.data;
        
    }
    
    public String forward(int steps) {

        while(curr.next!=null && steps>0){
            curr=curr.next;
            steps--;
        }
        return curr.data;
        
    }
}


 */