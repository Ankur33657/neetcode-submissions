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
        ListNode res=null;
        ListNode ans=null;
        while(list1!=null && list2!=null){
            int data;
            if(list1.val<=list2.val){
               data=list1.val;
               list1=list1.next;
            }else{
                data=list2.val;
                list2=list2.next;
            }
            ListNode newNode=new ListNode(data);
            if(res==null){
                
                res=newNode;
                ans=res;
            }else{
                res.next=newNode;
                res=res.next;
            }
        }
        while(list1!=null){
            ListNode newNode=new ListNode(list1.val);
            if(res==null){
                res=newNode;
                ans=res;
                
                }
            else{
                res.next=newNode;
                res=res.next;
            }
            list1=list1.next;
        }
        while(list2!=null){
            ListNode newNode=new ListNode(list2.val);
            if(res==null){
                res=newNode;
                ans=res;
            }
            else{
                res.next=newNode;
                res=res.next;
            }
            list2=list2.next;
        }
        return ans;
    }
}