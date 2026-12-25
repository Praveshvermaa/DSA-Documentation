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
    public ListNode mergeKLists(ListNode[] lists) {
        PriorityQueue<ListNode> pq= new PriorityQueue<>((a,b)->Integer.compare(a.val,b.val));
        for(int i=0;i<lists.length;i++){
            ListNode temp= lists[i];
            if(temp!=null) pq.offer(temp);
        }
        ListNode head = new ListNode(-1);
        ListNode curr = head;

        while(!pq.isEmpty()){
            ListNode min = pq.poll();
            ListNode next = min.next;
            min.next = null;
            curr.next = min;
            curr = curr.next;
            if(next!=null){
                pq.offer(next);
            }
        }
        return head.next;
    }
}