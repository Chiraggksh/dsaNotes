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