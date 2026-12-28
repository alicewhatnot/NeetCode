/**
 * Definition for singly-linked list.
 * struct ListNode {
 *     int val;
 *     ListNode *next;
 *     ListNode() : val(0), next(nullptr) {}
 *     ListNode(int x) : val(x), next(nullptr) {}
 *     ListNode(int x, ListNode *next) : val(x), next(next) {}
 * };
 */

class Solution {
public:
    ListNode* removeNthFromEnd(ListNode* head, int n) {
        ListNode dummy(0, head);

        ListNode* left = &dummy;
        ListNode* right = head;

        for (int i = 0; i < n - 1; i++) {
            right = right->next;
        }

        while (right->next != nullptr) {
            left = left->next;
            right = right->next;
        }

        ListNode* toDelete = left->next;
        left->next = toDelete->next;
        delete toDelete;

        return dummy.next;
    }
};