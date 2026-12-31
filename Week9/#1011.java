class Solution {
    public int shipWithinDays(int[] weights, int days) {
        int left = 0;
        int right = 0;

        for (int weight : weights) {
            if (weight > left) {
                left = weight; // Minimum possible capacity: heaviest single package
            }
            right += weight;   // Maximum possible capacity: ship everything in 1 day
        }

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (canShip(weights, days, mid)) {
                right = mid; // Try a smaller ship capacity
            } else {
                left = mid + 1; // Need a larger ship capacity
            }
        }

        return left;
    }

    private boolean canShip(int[] weights, int days, int capacity) {
        int daysNeeded = 1;
        int currentLoad = 0;

        for (int weight : weights) {
            if (currentLoad + weight > capacity) {
                daysNeeded++;
                currentLoad = weight;
                if (daysNeeded > days) {
                    return false;
                }
            } else {
                currentLoad += weight;
            }
        }

        return true;
    }
}
