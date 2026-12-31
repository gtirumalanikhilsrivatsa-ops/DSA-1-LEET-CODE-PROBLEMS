class Solution {
    public int minSpeedOnTime(int[] dist, double hour) {
        int n = dist.length;

        // Each of the first (n - 1) trains takes at least 1 hour (waiting until the next integer hour).
        // The last train still takes strictly positive time, so hour must be > n - 1.
        if (hour <= n - 1) {
            return -1;
        }

        int left = 1;
        int right = 10_000_000; // Per constraints, the answer will not exceed 10^7

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (canArrive(dist, hour, mid)) {
                right = mid; // Try a slower speed
            } else {
                left = mid + 1; // Need a faster speed
            }
        }

        return left;
    }

    private boolean canArrive(int[] dist, double hour, int speed) {
        double time = 0.0;
        int n = dist.length;

        // First n - 1 trains must round up to the next integer hour
        for (int i = 0; i < n - 1; i++) {
            time += (dist[i] + speed - 1) / speed;
        }

        // Last train does not require waiting after arrival
        time += (double) dist[n - 1] / speed;

        return time <= hour;
    }
}
