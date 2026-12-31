class Solution {
    public int[] sortArray(int[] nums) {
        int n = nums.length;

        // 1. Build a max heap from the array
        for (int i = n / 2 - 1; i >= 0; i--) {
            heapify(nums, n, i);
        }

        // 2. Repeatedly extract the maximum element and place it at the end
        for (int i = n - 1; i > 0; i--) {
            int temp = nums[0];
            nums[0] = nums[i];
            nums[i] = temp;

            // Restore max-heap property on the reduced heap [0..i-1]
            heapify(nums, i, 0);
        }

        return nums;
    }

    private void heapify(int[] nums, int heapSize, int root) {
        int largest = root;
        int left = 2 * root + 1;
        int right = 2 * root + 2;

        if (left < heapSize && nums[left] > nums[largest]) {
            largest = left;
        }

        if (right < heapSize && nums[right] > nums[largest]) {
            largest = right;
        }

        if (largest != root) {
            int temp = nums[root];
            nums[root] = nums[largest];
            nums[largest] = temp;

            heapify(nums, heapSize, largest);
        }
    }
}
