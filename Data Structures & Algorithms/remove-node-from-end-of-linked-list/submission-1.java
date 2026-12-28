/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val; }
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode removeNthFromEnd(ListNode head, int n) {
        ListNode curr = head;
        int nodes = 0;

        while (curr != null) {
            curr = curr.next;
            nodes++;
        }

        int removal = nodes - n;
        System.out.println(removal);

        if (removal == 0) { return head.next; }

        curr = head;

        for (int i = 0; i < removal - 1; i++) {
            if (curr.next != null) {
                System.out.println("skipping " + curr.val);
                curr = curr.next;

            }
        }


        curr.next = curr.next.next;
        return head;
    
    }
}