/* The isBadVersion API is defined in the parent class VersionControl.
      boolean isBadVersion(int version); */

public class Solution extends VersionControl {
    public int firstBadVersion(int n) {
        int left = 1;
        int right = n;

        while (left < right) {
            int mid = left + (right - left) / 2;

            if (isBadVersion(mid)) {
                // mid may be the first bad version; search [left..mid]
                right = mid;
            } else {
                // Everything up to mid is good; search [mid + 1..right]
                left = mid + 1;
            }
        }

        return left;
    }
}
