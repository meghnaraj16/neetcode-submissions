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
    public ListNode reverseList(ListNode head) {
        if(head == null || head.next==null) {
            return head;
        }
        ListNode current = head.next;
        ListNode temp = head;
        ListNode prev = head;
        while(current.next != null) {
            temp = current;
            current = current.next;
            temp.next = prev;
            prev = temp;
        }
        temp = current;
        temp.next = prev;
        head.next = null;
        return temp;
    }
}
