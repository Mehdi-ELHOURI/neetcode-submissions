/**
 * Definition for singly-linked list.
 * public class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode() {}
 *     ListNode(int val) { this.val = val;
 *     ListNode(int val, ListNode next) { this.val = val; this.next = next; }
 * }
 */

class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || head.next == null || k == 1)
            return head;

        ListNode prev = null, curr = head, kNode = head;
        int i = 0;
        while (kNode != null && i < k) {
            kNode = kNode.next;
            i++;
        }
        if (i == k) {
            while (curr != kNode) {
                ListNode next = curr.next;
                curr.next = prev;
                prev = curr;
                curr = next;
            }
            head.next = reverseKGroup(kNode, k);
            return prev;
        }
        return head;
    }
}