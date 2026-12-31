import java.util.Arrays;

class Solution {
    public String largestNumber(int[] nums) {
        String[] strs = new String[nums.length];
        for (int i = 0; i < nums.length; i++) {
            strs[i] = String.valueOf(nums[i]);
        }

        // Sort so that a comes before b if concatenation (a + b) > (b + a)
        Arrays.sort(strs, (a, b) -> (b + a).compareTo(a + b));

        // Edge case: if the largest element is "0", all elements are "0"
        if (strs[0].equals("0")) {
            return "0";
        }

        StringBuilder result = new StringBuilder();
        for (String s : strs) {
            result.append(s);
        }

        return result.toString();
    }
}
