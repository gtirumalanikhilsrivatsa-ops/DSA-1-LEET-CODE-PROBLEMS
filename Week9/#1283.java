class Solution {
    public int smallestDivisor(int[] nums, int threshold) {
        int left = 1;
        int right = 1;

        for (int num : nums) {
            if (num > right) {
                right = num;
            }
        }

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (isValid(nums, threshold, mid)) {
                right = mid; // Try a smaller divisor
            } else {
                left = mid + 1; // Need a larger divisor to reduce the sum
            }
        }

        return left;
    }

    private boolean isValid(int[] nums, int threshold, int divisor) {
        int sum = 0;

        for (int num : nums) {
            // Ceiling division: ceil(num / divisor)
            sum += (num + divisor - 1) / divisor;
            if (sum > threshold) {
                return false;
            }
        }

        return true;
    }
}
