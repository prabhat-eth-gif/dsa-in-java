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
    public ListNode mergeTwoLists(ListNode list1, ListNode list2) {

        ListNode ll = new ListNode(-1);
        ListNode tail = ll;

        ListNode first = list1;
        ListNode sec = list2;


        while(first != null && sec != null){
        if(first.val < sec.val){
            tail.next = first;
            first= first.next;
        }
        else{
            tail.next = sec;
            sec = sec.next;
        }
        tail = tail.next;

        }

        if( first != null){
            tail.next = first;
            first = first.next;
        }
        if(sec != null){
            tail.next = sec;
            sec = sec.next;
        }
        return ll.next;

    }
}