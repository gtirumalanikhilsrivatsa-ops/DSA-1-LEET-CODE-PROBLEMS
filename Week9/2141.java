class Solution {
    public long maxRunTime(int n, int[] batteries) {
        long totalPower = 0;
        for (int battery : batteries) {
            totalPower += battery;
        }

        long left = 1;
        long right = totalPower / n; // Upper bound: average power per computer

        while (left < right) {
            // Bias mid toward right to avoid infinite loop when left = mid
            long mid = left + (right - left + 1) / 2;

            if (canRun(n, batteries, mid)) {
                left = mid; // Possible to run for `mid` minutes; try longer
            } else {
                right = mid - 1; // Not enough usable power; try shorter
            }
        }

        return left;
    }

    private boolean canRun(int n, int[] batteries, long targetTime) {
        long usablePower = 0;
        long requiredPower = n * targetTime;

        for (int battery : batteries) {
            // A single battery can power at most 1 computer per minute,
            // so it can contribute at most `targetTime` minutes total.
            usablePower += Math.min(battery, targetTime);
            if (usablePower >= requiredPower) {
                return true;
            }
        }

        return false;
    }
}
