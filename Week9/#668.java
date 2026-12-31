class Solution {
    public int findKthNumber(int m, int n, int k) {
        // Iterate over the smaller dimension to speed up counting
        if (m > n) {
            return findKthNumber(n, m, k);
        }

        int left = 1;
        int right = m * n;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (countLessOrEqual(m, n, mid) < k) {
                left = mid + 1; // Need a larger value
            } else {
                right = mid; // mid could be the k-th smallest; try smaller values
            }
        }

        return left;
    }

    private int countLessOrEqual(int m, int n, int target) {
        int count = 0;

        for (int i = 1; i <= m; i++) {
            // In row i, values are i*1, i*2, ..., i*n
            // Count of values <= target is floor(target / i), capped at n
            count += Math.min(target / i, n);
        }

        return count;
    }
}
