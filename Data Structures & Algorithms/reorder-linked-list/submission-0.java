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
    public void reorderList(ListNode head) {

        // finding the middle
        int nodes = 0;
        ListNode node = head;
        while (node != null) {
            node = node.next;
            nodes++;
        }
        int back = nodes / 2;
        int front = nodes - back;

        // stop at the last node of the front half
        ListNode frontTail = head;
        for (int i = 0; i < front - 1; i++) {
            frontTail = frontTail.next;
        }

        // cut the list in two
        node = frontTail.next;
        frontTail.next = null;

        // reversing the back half
        ListNode prev = null;
        while (node != null) {
            ListNode next = node.next;
            node.next = prev;
            prev = node;
            node = next;
        }

        // merging
        ListNode mid = prev;
        while (mid != null) {
            ListNode headTemp = head.next;
            ListNode midTemp = mid.next;

            head.next = mid;
            mid.next = headTemp;

            head = headTemp;
            mid = midTemp;
        }
    }
}
