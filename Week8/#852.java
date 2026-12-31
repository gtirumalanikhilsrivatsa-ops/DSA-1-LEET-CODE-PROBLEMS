class Solution {
    public int peakIndexInMountainArray(int[] arr) {
        int left = 0;
        int right = arr.length - 1;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (arr[mid] < arr[mid + 1]) {
                // On the ascending slope; peak is strictly to the right
                left = mid + 1;
            } else {
                // On the descending slope (or at the peak); peak is at mid or to the left
                right = mid;
            }
        }

        return left;
    }
}
