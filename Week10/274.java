class Solution {
    public int hIndex(int[] citations) {
        int n = citations.length;
        int[] buckets = new int[n + 1];

        // Count how many papers have each citation count.
        // Any citation count >= n is grouped into buckets[n] since h-index cannot exceed n.
        for (int c : citations) {
            if (c >= n) {
                buckets[n]++;
            } else {
                buckets[c]++;
            }
        }

        // Accumulate papers from highest citation count down to 0
        int papers = 0;
        for (int i = n; i >= 0; i--) {
            papers += buckets[i];
            if (papers >= i) {
                return i;
            }
        }

        return 0;
    }
}
