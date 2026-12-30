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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        
        ListNode curr = new ListNode();
        ListNode head = curr;

        int rem = 0;

        while (l1 != null || l2 != null) {
            
            int sum = (l1 != null ? l1.val : 0) + (l2 != null ? l2.val : 0) + rem;
            rem = 0;
            

            if (sum > 9) {
                int mod = sum % 10;
                rem = sum / 10;

                curr.next = new ListNode(mod);
                curr = curr.next;
            } else {
                curr.next = new ListNode(sum);
                curr = curr.next;
            }

            if (l1 != null) { l1 = l1.next; }
            if (l2 != null) { l2 = l2.next; }
        }

        if (rem != 0) {
            curr.next = new ListNode(rem);
        }

        return head.next;


    }
}



