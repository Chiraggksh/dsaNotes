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

 */