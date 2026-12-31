import java.util.Arrays;

class Solution {
    public int maxDistance(int[] position, int m) {
        Arrays.sort(position);

        int n = position.length;
        int left = 1;
        // Maximum possible minimum distance is the full span divided by (m - 1) gaps
        int right = (position[n - 1] - position[0]) / (m - 1);
        int answer = 1;

        while (left <= right) {
            int mid = left + (right - left) / 2;

            if (canPlaceBalls(position, m, mid)) {
                answer = mid;    // Valid force; try to maximize it further
                left = mid + 1;
            } else {
                right = mid - 1; // Too large; need a smaller minimum force
            }
        }

        return answer;
    }

    private boolean canPlaceBalls(int[] position, int m, int minForce) {
        int count = 1;
        int lastPlaced = position[0];

        for (int i = 1; i < position.length; i++) {
            if (position[i] - lastPlaced >= minForce) {
                count++;
                lastPlaced = position[i];
                if (count >= m) {
                    return true;
                }
            }
        }

        return false;
    }
}
