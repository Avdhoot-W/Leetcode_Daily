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
    public ListNode removeNthFromEnd(ListNode head, int n){
        int count = 0;
        ListNode cur = head;
        if(head.next == null){
            head = null;
        }
        if(head!=null){
            while(cur != null){
                count++;
                cur = cur.next;
            }
            int index = count - n;
            System.out.println(count);
            System.out.println(index);
            cur = head;
            if(index == 0){
                return head.next;
            }
            //System.out.println(head);
            for(int i = 1; i < index; i++){
                cur = cur.next;
            }
            if(cur != null && cur.next != null)
                cur.next=cur.next.next;
        }
        return head;
    }
}