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
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head;
        ListNode revHead = null;
        ListNode revTail = null;

        ListNode start = head;
        int len = 1;
        while(temp != null){

            if(len == k){
                ListNode nextNode = null;
                if(temp.next != null)nextNode = temp.next;

                ListNode revNode = reverse(start, k);

                if(revHead == null){
                    revHead = revNode;
                    revTail = start;
                }else{
                    revTail.next = revNode;
                    revTail = start;
                }

                start = nextNode;

                temp = nextNode;
                len = 1;
            }
            
            if(temp != null)temp = temp.next;
            len++;
        }

        if(start != null){
            revTail.next = start;
        }
    
        return revHead;
    }
    public ListNode reverse(ListNode start, int k ){
        ListNode rev = null;

        while(k > 0){
            ListNode node = start;
            start = start.next;

            node.next = rev;
            rev = node;
            k--;
        }

        return rev;
    }
}
