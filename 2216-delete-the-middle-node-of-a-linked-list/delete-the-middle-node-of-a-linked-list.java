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
    public ListNode deleteMiddle(ListNode head) {
        if(head==null) return null;
        int l=lenLL(head);
        int mid=(l/2)+1;
        int count=1;
        ListNode curr=head;
        ListNode prev=null;
        if(l==1){
            return null;
        }
        while(curr!=null){
            if(count==mid){
                prev.next=curr.next;
                curr.next=null;
                break;
            }
            count++;
            prev=curr;
            curr=curr.next;
        }
        return head;
    }
}