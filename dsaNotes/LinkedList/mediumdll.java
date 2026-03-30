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

class ReveseKGroups {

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