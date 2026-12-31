class Solution {
    public int splitArray(int[] nums, int k) {
        int left = 0;
        int right = 0;

        for (int num : nums) {
            if (num > left) {
                left = num; // Minimum possible largest sum: max single element
            }
            right += num;   // Maximum possible largest sum: sum of entire array
        }

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (canSplit(nums, k, mid)) {
                right = mid; // Try a smaller maximum subarray sum
            } else {
                left = mid + 1; // Need a larger maximum subarray sum
            }
        }

        return left;
    }

    private boolean canSplit(int[] nums, int k, int maxSum) {
        int subarrays = 1;
        int currentSum = 0;

        for (int num : nums) {
            if (currentSum + num > maxSum) {
                subarrays++;
                currentSum = num;
                if (subarrays > k) {
                    return false;
                }
            } else {
                currentSum += num;
            }
        }

        return true;
    }
}
