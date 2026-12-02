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
    public ListNode middleNode(ListNode head) {
        ListNode temp = head;
        int len = 0;

        while(temp != null){
            len++;
            temp = temp.next;
        }

        int middle = len/2;
        len = 0;
        ListNode ans = null;
        temp = head;
        while(temp != null){
            if(middle == len){
                ans = temp;
            }
            len++;
            temp = temp.next;
        }
    return ans;
    }     
}