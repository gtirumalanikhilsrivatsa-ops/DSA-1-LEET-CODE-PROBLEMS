class Solution {
    public int minDays(int[] bloomDay, int m, int k) {
        // Impossible if we need more flowers than exist in the garden
        if ((long) m * k > bloomDay.length) {
            return -1;
        }

        int left = Integer.MAX_VALUE;
        int right = Integer.MIN_VALUE;

        for (int day : bloomDay) {
            if (day < left) left = day;
            if (day > right) right = day;
        }

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (canMakeBouquets(bloomDay, m, k, mid)) {
                right = mid; // Try an earlier day
            } else {
                left = mid + 1; // Need to wait longer
            }
        }

        return left;
    }

    private boolean canMakeBouquets(int[] bloomDay, int m, int k, int currentDay) {
        int bouquets = 0;
        int adjacentFlowers = 0;

        for (int day : bloomDay) {
            if (day <= currentDay) {
                adjacentFlowers++;
                if (adjacentFlowers == k) {
                    bouquets++;
                    adjacentFlowers = 0;
                    if (bouquets >= m) {
                        return true;
                    }
                }
            } else {
                adjacentFlowers = 0; // Reset streak if flower hasn't bloomed
            }
        }

        return false;
    }
}
