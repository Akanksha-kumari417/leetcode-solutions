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
    public ListNode merge(ListNode list1, ListNode list2) {

        ListNode dummyNode = new ListNode(-1);
        ListNode res = dummyNode;

        while (list1 != null && list2 != null) {

            if (list1.val <= list2.val) {
                res.next = list1;
                res = list1;
                list1 = list1.next;
            }
            else {
                res.next = list2;
                res = list2;
                list2 = list2.next;
            }
        }

        // Attach the remaining nodes
        if (list1 != null) {
            res.next = list1;
        }
        else {
            res.next = list2;
        }

        return dummyNode.next;
    }

    public ListNode flattenLinkedList(ListNode[] lists, int index) {

        // Base condition
        if (index == lists.length - 1) {
            return lists[index];
        }

        // Recursively merge the remaining lists
        ListNode mergedHead = flattenLinkedList(lists, index + 1);

        // Merge current list with the merged remaining lists
        ListNode head = merge(lists[index], mergedHead);

        return head;
    }
    
    public ListNode mergeKLists(ListNode[] lists) {
         if (lists.length == 0) return null;

        return flattenLinkedList(lists, 0);
    }
}