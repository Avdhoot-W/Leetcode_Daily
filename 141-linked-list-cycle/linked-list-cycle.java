/**
 * Definition for singly-linked list.
 * class ListNode {
 *     int val;
 *     ListNode next;
 *     ListNode(int x) {
 *         val = x;
 *         next = null;
 *     }
 * }
 */
public class Solution {
    public boolean hasCycle(ListNode head) {
        if(head == null || head.next ==null || head.next.next == null) 
            return false;
        HashMap<ListNode, Integer> map = new HashMap<>();
        ListNode cur = head;
        while(cur != null){
            map.put(cur, map.getOrDefault(cur,0)+1);
            if(map.get(cur) > 1)
                return true;
            cur = cur.next;
        }
        
        return false;

    }
}