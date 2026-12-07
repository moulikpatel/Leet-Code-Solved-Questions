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
    static int lenLL(ListNode head){
        if(head==null){
            return 0;
        }
        int count=0;
        ListNode temp=head;
        while(temp!=null){
            count++;
            temp=temp.next;
        }
        return count;
    }
    public ListNode middleNode(ListNode head) {
        int l=lenLL(head);
        if(head==null) return head;
        int mid=(l/2)+1;
        int count=1;
        ListNode result=null;
        ListNode temp=head;
        while(temp!=null){
            if(count==mid){
                result=temp;
                break;
            }
            count++;
            temp=temp.next;
        }
       return result;
    }
}