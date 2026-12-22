class Solution {
    public String shiftingLetters(String s, int[][] shifts) {
        int n = s.length();
        int[] diff = new int[n + 1];

        for (int[] sh : shifts) {
            int start = sh[0];
            int end = sh[1];
            int delta = (sh[2] == 1) ? 1 : -1;

            diff[start] += delta;
            diff[end + 1] -= delta;
        }

        char[] result = new char[n];
        int runningShift = 0;

        for (int i = 0; i < n; i++) {
            runningShift += diff[i];
            int current = s.charAt(i) - 'a';
            int shifted = ((current + runningShift) % 26 + 26) % 26;
            result[i] = (char) ('a' + shifted);
        }

        return new String(result);
    }
}
