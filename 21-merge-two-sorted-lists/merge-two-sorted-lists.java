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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {
        ListNode dummy1 = new ListNode(-1);
        ListNode dummy = dummy1;
        
        while(list1 != null || list2 != null){
             ListNode curr1 = new ListNode(-1);
             ListNode curr2 = new ListNode(-1);
             int val1 = Integer.MAX_VALUE;
             int val2 = Integer.MAX_VALUE;

             if(list1 != null){
                val1 = list1.val;
                curr1 = new ListNode(list1.val);
             }

             if(list2 != null){
                val2 = list2.val;
                curr2 = new ListNode(list2.val);
             }

             if(val1 <= val2){
                dummy.next = curr1;
                dummy = dummy.next;
                list1 = list1.next;
             }
             else{
                dummy.next = curr2;
                dummy = dummy.next;
                list2 = list2.next;
             }
            
        }
        return dummy1.next;
    }
}