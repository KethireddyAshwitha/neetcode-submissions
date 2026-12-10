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
    public ListNode addTwoNumbers(ListNode l1, ListNode l2) {
        ListNode temp1 = l1;
        ListNode temp2 = l2;
        int carry = 0;
        ListNode head = new ListNode(-1);
        ListNode headTemp = head;

        while(temp1 != null && temp2 != null){
            int sum = temp1.val + temp2.val + carry;

            ListNode node = new ListNode(sum % 10);

            carry = 0;
            if(sum > 9){
                carry = sum/10;
            }

            headTemp.next = node;
            headTemp = node;

            temp1 = temp1.next;
            temp2 = temp2.next;
        }

        while(temp1 != null){
            int sum = temp1.val + carry;
            ListNode node = new ListNode(sum % 10);
            carry = 0;
            
            if(sum > 9){
                carry = sum/10;
            }
            
            headTemp.next = node;
            headTemp = node;
            temp1 = temp1.next;
        }

        while(temp2 != null){
            int sum = temp2.val + carry;
            ListNode node = new ListNode(sum % 10);
            carry = 0;
            
            if(sum > 9){
                carry = sum/10;
            }
            
            headTemp.next = node;
            headTemp = node;
            temp2 = temp2.next;
        }

        if(carry > 0){
            ListNode node = new ListNode(carry);
            headTemp.next = node;
        }

        return head.next;

    }
}
