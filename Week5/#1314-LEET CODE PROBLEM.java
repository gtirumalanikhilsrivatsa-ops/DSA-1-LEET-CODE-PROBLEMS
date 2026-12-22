class Solution {
    public int[][] matrixBlockSum(int[][] mat, int k) {

        int m = mat.length;
        int n = mat[0].length;

        int[][] prefix = new int[m + 1][n + 1];

        for (int i = 1; i <= m; i++) {
            for (int j = 1; j <= n; j++) {

                prefix[i][j] = mat[i - 1][j - 1]
                             + prefix[i - 1][j]
                             + prefix[i][j - 1]
                             - prefix[i - 1][j - 1];
            }
        }

        int[][] answer = new int[m][n];

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {

                int row1 = Math.max(0, i - k);
                int col1 = Math.max(0, j - k);

                int row2 = Math.min(m - 1, i + k);
                int col2 = Math.min(n - 1, j + k);

                answer[i][j] = prefix[row2 + 1][col2 + 1]
                             - prefix[row1][col2 + 1]
                             - prefix[row2 + 1][col1]
                             + prefix[row1][col1];
            }
        }

        return answer;
    }
}
