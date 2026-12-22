import java.util.TreeSet;

class Solution {
    public int maxSumSubmatrix(int[][] matrix, int k) {
        int rows = matrix.length;
        int cols = matrix[0].length;

        // Follow-up: iterate over the smaller dimension to minimize strip pairs.
        boolean rowsAreSmaller = rows <= cols;
        int outerLimit = rowsAreSmaller ? rows : cols;
        int innerLimit = rowsAreSmaller ? cols : rows;

        int ans = Integer.MIN_VALUE;

        for (int i = 0; i < outerLimit; i++) {
            int[] stripSum = new int[innerLimit];

            for (int j = i; j < outerLimit; j++) {
                int kadaneMax = Integer.MIN_VALUE;
                int kadaneCur = 0;

                for (int p = 0; p < innerLimit; p++) {
                    int val = rowsAreSmaller ? matrix[j][p] : matrix[p][j];
                    stripSum[p] += val;

                    kadaneCur = Math.max(stripSum[p], kadaneCur + stripSum[p]);
                    kadaneMax = Math.max(kadaneMax, kadaneCur);
                }

                if (kadaneMax <= k) {
                    ans = Math.max(ans, kadaneMax);
                    if (ans == k) {
                        return k;
                    }
                    continue;
                }

                ans = Math.max(ans, maxSubarrayNoLargerThanK(stripSum, k));
                if (ans == k) {
                    return k;
                }
            }
        }

        return ans;
    }

    private int maxSubarrayNoLargerThanK(int[] nums, int k) {
        TreeSet<Integer> prefixSums = new TreeSet<>();
        prefixSums.add(0);

        int prefix = 0;
        int best = Integer.MIN_VALUE;

        for (int num : nums) {
            prefix += num;
            Integer target = prefixSums.ceiling(prefix - k);
            if (target != null) {
                best = Math.max(best, prefix - target);
            }
            prefixSums.add(prefix);
        }

        return best;
    }
}
