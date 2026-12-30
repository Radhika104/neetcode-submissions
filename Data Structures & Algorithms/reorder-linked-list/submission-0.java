class Solution {
    public void reorderList(ListNode head) {

        if(head == null || head.next == null) return;

        // 1. Find middle
        ListNode slow = head;
        ListNode fast = head.next;

        while(fast != null && fast.next != null) {
            slow = slow.next;
            fast = fast.next.next;
        }

        // 2. Reverse second half
        ListNode second = slow.next;
        ListNode prev = null;
        slow.next = null;

        while(second != null) {
            ListNode tmp = second.next;
            second.next = prev;
            prev = second;
            second = tmp;
        }

        second = prev; // IMPORTANT: new head of reversed list

        // 3. Merge both halves
        ListNode first = head;

        while(second != null) {
            ListNode tmp1 = first.next;
            ListNode tmp2 = second.next;

            first.next = second;
            second.next = tmp1;

            first = tmp1;
            second = tmp2;
        }
    }
}