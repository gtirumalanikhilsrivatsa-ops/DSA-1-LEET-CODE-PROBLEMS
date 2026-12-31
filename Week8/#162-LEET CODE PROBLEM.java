class Solution {
    public int findPeakElement(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (nums[mid] < nums[mid + 1]) {
                // Slope is ascending: at least one peak lies in [mid + 1 .. right]
                left = mid + 1;
            } else {
                // Slope is descending: a peak lies in [left .. mid]
                right = mid;
            }
        }

        return left;
    }
}
