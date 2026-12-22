class Solution {
    public int subarraysDivByK(int[] nums, int k) {

        int[] remainderCount = new int[k];

        remainderCount[0] = 1;

        int sum = 0;
        int count = 0;

        for (int i = 0; i < nums.length; i++) {

            sum += nums[i];

            int remainder = ((sum % k) + k) % k;

            count += remainderCount[remainder];

            remainderCount[remainder]++;
        }

        return count;
    }
}
