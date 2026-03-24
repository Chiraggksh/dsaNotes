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
                after u have stored in array just head se traverse kroww and krte jao storeee and data change
 */