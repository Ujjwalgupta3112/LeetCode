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
import java.util.Random;
class Solution {
    ListNode head;
    Random random = new Random();
    public Solution(ListNode head) {
        this.head = head;
    }
    public int getRandom() {
        int result = 0;
        ListNode current = head;
        int count = 1;
        while (current != null) {
            if (random.nextInt(count) == 0) {
                result = current.val;
            }
            current = current.next;
            count++;
        }
        return result;
    }
}

/**
 * Your Solution object will be instantiated and called as such:
 * Solution obj = new Solution(head);
 * int param_1 = obj.getRandom();
 */