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
    public void reverseLinkedList(ListNode head){
        ListNode prev = null;
        ListNode curr = head;
        while(curr != null){
            ListNode nextNode = curr.next;
            curr.next = prev;
            prev = curr;
            curr = nextNode;
        }
    }
    public ListNode getKthNode(ListNode temp, int k){
        k -= 1; // temp is already at head
        while(temp != null && k > 0){
            k--;
            temp = temp.next;
        }
        return temp;
    }
    public ListNode reverseKGroup(ListNode head, int k) {
        ListNode temp = head;
        ListNode prevLast = null;
        while(temp != null){
            ListNode kthNode = getKthNode(temp,k);
            if(kthNode == null){
                if(prevLast != null) prevLast.next = temp;
                break;
            }
             ListNode nextNode = kthNode.next;
        kthNode.next = null;
        reverseLinkedList(temp);
        if(temp == head) head = kthNode;
        else{
            prevLast.next = kthNode;
        }
         prevLast = temp;
        temp = nextNode;
        }
       
        return head;
    }
}