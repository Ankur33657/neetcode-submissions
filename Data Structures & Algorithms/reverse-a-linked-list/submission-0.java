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
    public static ListNode reverseLinkedList(ListNode head){
        ListNode pre=null;
        ListNode curr=head;
        while(curr!=null){
            ListNode nxtNode=curr.next;
            curr.next=pre;
            pre=curr;
            curr=nxtNode;
        }
        return pre;

    }
    public ListNode reverseList(ListNode head) {
        return reverseLinkedList(head);
    }
}
