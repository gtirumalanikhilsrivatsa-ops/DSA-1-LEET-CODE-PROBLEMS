class Solution {
    public int maximumCandies(int[] candies, long k) {
        int left = 1;
        int right = 0;

        for (int candy : candies) {
            if (candy > right) {
                right = candy;
            }
        }

        int answer = 0;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (canAllocate(candies, k, mid)) {
                answer = mid;   // Possible to give `mid` candies; try more
                left = mid + 1;
            } else {
                right = mid - 1; // Too many candies per child; try fewer
            }
        }

        return answer;
    }

    private boolean canAllocate(int[] candies, long k, int perChild) {
        long count = 0;

        for (int candy : candies) {
            count += candy / perChild;
            if (count >= k) {
                return true; // Early exit avoids unnecessary work
            }
        }

        return false;
    }
}
