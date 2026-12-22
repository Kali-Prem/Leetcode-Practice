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
        ListNode prev = null;
        ListNode curr = head;
        ListNode ans = solve(prev,curr);
        return ans;
    }
    public ListNode solve(ListNode prev, ListNode curr){
        // Base case - ye sirf last me ek baar run hoga 
        if(curr == null){
            return prev;
        }

        // 1 case hum solve krenge banki recursion krega
        ListNode forward = curr.next;
        curr.next = prev;
        prev = curr;
        curr = forward;

        // recursive code
        ListNode ans = solve(prev,curr);
        return ans;

    }
}
