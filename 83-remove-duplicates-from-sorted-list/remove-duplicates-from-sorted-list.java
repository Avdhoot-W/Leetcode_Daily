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
    public ListNode deleteDuplicates(ListNode head) {
        //using this approach bcoz this is a sorted LinkedList
        //I previously used HashMap for this and it worked actually, now trying another simpler approach
        ListNode cur = head;
        if(head != null){
            while(cur != null && cur.next != null){
                int temp = cur.val;
                if(cur.next.val == temp){
                    cur.next = cur.next.next;
                }else{
                    cur = cur.next;
                }
            }
        }
        return head;
        
    }
}