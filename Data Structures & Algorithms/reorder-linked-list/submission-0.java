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
    public void reorderList(ListNode head) {
       ListNode slow = head;
       ListNode fast = head;

       while(fast != null && fast.next != null){
        slow = slow.next;
        fast = fast.next.next;
       }

        ListNode rev = null;
        ListNode temp = slow.next;
        slow.next = null;        

        while(temp != null){
            ListNode node = temp;
            temp = temp.next;
            node.next = rev;
            rev = node;
        }


        ListNode node1 = head.next;
        ListNode node2 = rev;
        boolean flag = false;
       
        ListNode finalHead = head;

        while(node1 != null && node2 != null){
            if(flag){
                finalHead.next = node1;
                node1 = node1.next;
                flag = false;
            }else{
               finalHead.next = node2;
               node2 = node2.next;
                flag = true;
            }
            finalHead = finalHead.next;
        }

        if(node1 != null){
            finalHead.next = node1;
        }else if(node2 != null){
             finalHead.next = node2;
        }
       
    }
}
