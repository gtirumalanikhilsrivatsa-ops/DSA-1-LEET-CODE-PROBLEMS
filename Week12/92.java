class Solution {
    public ListNode reverseBetween(ListNode head, int left, int right) {
        if (head == null || left == right) {
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode prev = dummy;

        // 1. Move prev to the node immediately before position left
        for (int i = 1; i < left; i++) {
            prev = prev.next;
        }

        // 2. Reverse [left, right] in one pass by moving nodes to the front of the window
        ListNode curr = prev.next;
        for (int i = 0; i < right - left; i++) {
            ListNode nodeToMove = curr.next;
            curr.next = nodeToMove.next;
            nodeToMove.next = prev.next;
            prev.next = nodeToMove;
        }

        return dummy.next;
    }
}
