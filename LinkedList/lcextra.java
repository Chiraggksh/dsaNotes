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
