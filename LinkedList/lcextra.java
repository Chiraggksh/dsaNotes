package dsaNotes.LinkedList;

/* rotate list:

class Solution {
    public ListNode rotateRight(ListNode head, int k) {
        if(k==0) return head;
        if(head==null || head.next==null) return head;

        ListNode temp=head;
        int size=1;
        while(temp.next!=null){
            temp=temp.next;
            size++;
        }
        temp.next=head;

        k=k%size;
        int idx=size-k;

        temp=head;

        while(idx!=1){
            temp=temp.next;
            idx--;

        }
        head=temp.next;
        temp.next=null;
        return head;
    }
}

basic khudse approach orrr rather than subtracting from size we can use this approach

class Solution {
    public int listSize(ListNode head){
        int size=0;
        ListNode temp=head;

        while(temp!=null){
            size++;
            temp=temp.next;

        }
        return size;
    }

    public ListNode rotateRight(ListNode head, int k) {
        if(head==null || head.next==null) return head;
        int sz=listSize(head);
        k=k%sz;

        
        if(k==0) return head;

        ListNode slow=head;
        ListNode fast=head;

        while(k>0){
            fast=fast.next;
            k--;
        }
        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next;
        }

        fast.next=head;
        head=slow.next;
        slow.next=null;

        return head;
    


        
    }
}
 */

/* max twin sum of linked list : lc 2130

brute toh bhai yehi rhega ki vector me storee kiaa and then i start se and j end se loop chlaa diaa....and max nikaal liaa

yaa firr we can use stack bhaii good approach ki lifo h toh end se check krrskte h--> stack me dalte jao and sum nikaalte jaoo huihuihui bss dhyaan rkhnaa stack me dalne k baad sirf n/2 hi chlnaa

and n=st.size/2 bss isse nikaal denge hum 

class Solution {

    public ListNode reverseList(ListNode head){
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

    public int pairSum(ListNode head) {
        ListNode fast=head.next;
        ListNode slow=head;

        while(fast!=null && fast.next!=null){
            slow=slow.next;
            fast=fast.next.next;
        }
        ListNode newHead=reverseList(slow.next);
        slow.next=null;

        fast=head;
        slow=newHead;
        int max=Integer.MIN_VALUE;

        while(fast!=null && slow!=null){
            max=Math.max(max,fast.val+slow.val);
            fast=fast.next;
            slow=slow.next;
        }

        return max;
        
    }
}

 */
