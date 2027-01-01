import java.util.ArrayDeque;
import java.util.Deque;

class Solution {
    public int shortestSubarray(int[] nums, int k) {
        int n = nums.length;
        long[] prefix = new long[n + 1];
        for (int i = 0; i < n; i++) {
            prefix[i + 1] = prefix[i] + nums[i];
        }

        Deque<Integer> deque = new ArrayDeque<>(); // Stores indices with increasing prefix sums
        int minLen = n + 1;

        for (int i = 0; i <= n; i++) {
            // 1. Valid subarray found: try to minimize length from the front
            while (!deque.isEmpty() && prefix[i] - prefix[deque.peekFirst()] >= k) {
                minLen = Math.min(minLen, i - deque.pollFirst());
            }

            // 2. Remove worse candidates from the back
            while (!deque.isEmpty() && prefix[i] <= prefix[deque.peekLast()]) {
                deque.pollLast();
            }

            // 3. Add current prefix index
            deque.offerLast(i);
        }

        return minLen <= n ? minLen : -1;
    }
}
