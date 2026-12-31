class Solution {
    public int[] relativeSortArray(int[] arr1, int[] arr2) {
        int[] count = new int[1001];

        // 1. Count frequency of each element in arr1
        for (int num : arr1) {
            count[num]++;
        }

        int index = 0;

        // 2. Place elements that appear in arr2, following arr2's exact order
        for (int num : arr2) {
            while (count[num] > 0) {
                arr1[index++] = num;
                count[num]--;
            }
        }

        // 3. Place remaining elements (not in arr2) in ascending order
        for (int num = 0; num < count.length; num++) {
            while (count[num] > 0) {
                arr1[index++] = num;
                count[num]--;
            }
        }

        return arr1;
    }
}
