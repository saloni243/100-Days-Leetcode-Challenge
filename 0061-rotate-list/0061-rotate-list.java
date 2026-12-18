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
    public ListNode rotateRight(ListNode head, int k) {
        if(head ==null || head.next == null) {
            return head;
        }

        int len = 1;
        ListNode tail = head;
        while(tail.next !=null){
            tail = tail.next;
            len++;
        }

        if( k%len ==0){
            return head;
        }else{
            k = k%len;
        }

        tail.next = head;

        int result = len-k;
        ListNode temp = head;


        for(int i=1 ;i<result;i++){
            temp = temp.next;
        }

        ListNode newhead = temp.next;
        temp.next = null;
        return newhead;
    }
}