class Solution {
    public ListNode reverseKGroup(ListNode head, int k) {
        if (head == null || k == 1) {
            return head;
        }

        ListNode dummy = new ListNode(0);
        dummy.next = head;
        ListNode groupPrev = dummy;

        while (true) {
            // 1. Find the kth node from groupPrev
            ListNode kth = groupPrev;
            for (int i = 0; i < k && kth != null; i++) {
                kth = kth.next;
            }
            if (kth == null) {
                break; // Fewer than k nodes left
            }

            ListNode groupStart = groupPrev.next;
            ListNode nextGroupStart = kth.next;

            // 2. Reverse the k nodes in place
            ListNode prev = nextGroupStart;
            ListNode curr = groupStart;
            while (curr != nextGroupStart) {
                ListNode nextTemp = curr.next;
                curr.next = prev;
                prev = curr;
                curr = nextTemp;
            }

            // 3. Rewire pointers and advance groupPrev
            groupPrev.next = kth;
            groupPrev = groupStart;
        }

        return dummy.next;
    }
}
