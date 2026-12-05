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
    public ListNode mergeNodes(ListNode head) {
        int sum = 0;
        ListNode temp1 = head;
        ListNode temp2 = head;
        int idx = -1;

        while(temp1 != null){
            if(temp1.val == 0 && idx == -1){
                idx = 0;
            }
            else if(temp1.val != 0 && idx == 0){
                sum += temp1.val;
            }
            else if(temp1.val == 0 && idx == 0){
                ListNode curr = new ListNode(sum);
                temp2.next = curr;
                temp2 = temp2.next;
                sum = 0;
            }
            temp1 = temp1.next;
        }
    return head.next;
    }
}