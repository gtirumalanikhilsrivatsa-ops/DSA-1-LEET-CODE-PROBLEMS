class Solution {
    public int minimumSize(int[] nums, int maxOperations) {
        int left = 1;
        int right = 1;

        for (int num : nums) {
            if (num > right) {
                right = num;
            }
        }

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (canAchieve(nums, maxOperations, mid)) {
                right = mid; // Try a smaller maximum bag size (penalty)
            } else {
                left = mid + 1; // Need a larger maximum bag size
            }
        }

        return left;
    }

    private boolean canAchieve(int[] nums, int maxOperations, int maxSize) {
        long operations = 0;

        for (int num : nums) {
            // To split a bag of size `num` into bags of at most `maxSize`:
            // Number of bags needed = ceil(num / maxSize)
            // Number of splits (operations) = number of bags - 1 = (num - 1) / maxSize
            operations += (num - 1) / maxSize;
            if (operations > maxOperations) {
                return false;
            }
        }

        return true;
    }
}
