class Solution {
    public long minimumTime(int[] time, int totalTrips) {
        int minTime = Integer.MAX_VALUE;
        for (int t : time) {
            if (t < minTime) {
                minTime = t;
            }
        }

        long left = 1;
        long right = (long) minTime * totalTrips; // Fastest bus doing all trips alone

        while (left < right) {
            long mid = left + (right - left) / 2;

            if (canComplete(time, totalTrips, mid)) {
                right = mid; // Try a smaller time
            } else {
                left = mid + 1; // Need more time
            }
        }

        return left;
    }

    private boolean canComplete(int[] time, int totalTrips, long currentTime) {
        long trips = 0;

        for (int t : time) {
            trips += currentTime / t;
            if (trips >= totalTrips) {
                return true; // Early exit avoids unnecessary work and overflow
            }
        }

        return false;
    }
}
