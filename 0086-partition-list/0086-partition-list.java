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
    public ListNode partition(ListNode head, int x) {
        if(head==null||head.next == null) return head;
        ListNode a = new ListNode(0);
        ListNode b = new ListNode(0);
        ListNode curr = head;
        ListNode acurr = a;
        ListNode bcurr = b;
        while(curr!=null){
            ListNode dum = new ListNode(curr.val);
            if(curr.val<x){
                acurr.next = dum;
                acurr = acurr.next;
            }else{
                bcurr.next = dum;
                bcurr = bcurr.next;
            }
            curr = curr.next;
        }
        acurr.next = b.next;
        return a.next;
    }
}