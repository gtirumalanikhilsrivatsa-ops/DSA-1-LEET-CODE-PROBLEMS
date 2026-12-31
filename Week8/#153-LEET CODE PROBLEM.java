class Solution {
    public int findMin(int[] nums) {
        int left = 0;
        int right = nums.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            // Minimum lies in [left..mid] (including mid)
            if (nums[mid] < nums[right]) {
                right = mid;
            } else {
                // Minimum lies strictly to the right of mid
                left = mid + 1;
            }
        }

        return nums[left];
    }
}
