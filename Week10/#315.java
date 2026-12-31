import java.util.ArrayList;
import java.util.List;

class Solution {
    public List<Integer> countSmaller(int[] nums) {
        int n = nums.length;
        int[] counts = new int[n];
        int[] indices = new int[n];
        int[] tempIndices = new int[n];

        for (int i = 0; i < n; i++) {
            indices[i] = i;
        }

        mergeSort(nums, indices, tempIndices, counts, 0, n - 1);

        List<Integer> result = new ArrayList<>(n);
        for (int count : counts) {
            result.add(count);
        }
        return result;
    }

    private void mergeSort(int[] nums, int[] indices, int[] tempIndices,
                           int[] counts, int left, int right) {
        if (left >= right) {
            return;
        }

        int mid = left + (right - left) / 2;
        mergeSort(nums, indices, tempIndices, counts, left, mid);
        mergeSort(nums, indices, tempIndices, counts, mid + 1, right);
        merge(nums, indices, tempIndices, counts, left, mid, right);
    }

    private void merge(int[] nums, int[] indices, int[] tempIndices,
                       int[] counts, int left, int mid, int right) {
        int i = left;
        int j = mid + 1;
        int k = left;
        int rightCount = 0; // Number of elements from the right half placed so far

        while (i <= mid && j <= right) {
            if (nums[indices[j]] < nums[indices[i]]) {
                // Element on the right is strictly smaller than the current left element
                rightCount++;
                tempIndices[k++] = indices[j++];
            } else {
                // Current left element is placed; add how many smaller right elements jumped ahead of it
                counts[indices[i]] += rightCount;
                tempIndices[k++] = indices[i++];
            }
        }

        // Remaining left elements are greater than or equal to every element in the right half
        while (i <= mid) {
            counts[indices[i]] += rightCount;
            tempIndices[k++] = indices[i++];
        }

        while (j <= right) {
            tempIndices[k++] = indices[j++];
        }

        for (int p = left; p <= right; p++) {
            indices[p] = tempIndices[p];
        }
    }
}
