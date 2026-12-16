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
        ListNode node = head;
        int count = 0;
        while(node != null) {
            node = node.next;
            count++;
        }
        if(count - n == 0) return head.next;
        node = head;
        int cnt = 0;
        while(cnt < count - 1) {
            if((cnt + 1) == (count - n)) {
                node.next = node.next.next;
                break;
            }
            node = node.next;
            cnt++;
        }
        return head;
    }
}
