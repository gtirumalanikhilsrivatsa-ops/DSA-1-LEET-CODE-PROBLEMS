class Solution {
    public int minimizedMaximum(int n, int[] quantities) {
        int left = 1;
        int right = 1;

        for (int q : quantities) {
            if (q > right) {
                right = q;
            }
        }

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (canDistribute(n, quantities, mid)) {
                right = mid; // Try a smaller maximum per store
            } else {
                left = mid + 1; // Need a larger maximum per store
            }
        }

        return left;
    }

    private boolean canDistribute(int n, int[] quantities, int maxPerStore) {
        int storesNeeded = 0;

        for (int q : quantities) {
            // Ceiling division: number of stores needed for this product type
            storesNeeded += (q + maxPerStore - 1) / maxPerStore;
            if (storesNeeded > n) {
                return false;
            }
        }

        return true;
    }
}
