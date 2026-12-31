class Solution {
    public boolean checkInclusion(String s1, String s2) {
        int n1 = s1.length();
        int n2 = s2.length();
        if (n1 > n2) {
            return false;
        }

        int[] s1Count = new int[26];
        int[] windowCount = new int[26];

        // Build initial counts for s1 and the first window of s2
        for (int i = 0; i < n1; i++) {
            s1Count[s1.charAt(i) - 'a']++;
            windowCount[s2.charAt(i) - 'a']++;
        }

        // Count how many of the 26 letters already match
        int matches = 0;
        for (int i = 0; i < 26; i++) {
            if (s1Count[i] == windowCount[i]) {
                matches++;
            }
        }

        // Slide the window across s2
        for (int i = 0; i < n2 - n1; i++) {
            if (matches == 26) {
                return true;
            }

            int rightIdx = s2.charAt(i + n1) - 'a';
            int leftIdx = s2.charAt(i) - 'a';

            // Include incoming character
            windowCount[rightIdx]++;
            if (windowCount[rightIdx] == s1Count[rightIdx]) {
                matches++;
            } else if (windowCount[rightIdx] == s1Count[rightIdx] + 1) {
                matches--;
            }

            // Exclude outgoing character
            windowCount[leftIdx]--;
            if (windowCount[leftIdx] == s1Count[leftIdx]) {
                matches++;
            } else if (windowCount[leftIdx] == s1Count[leftIdx] - 1) {
                matches--;
            }
        }

        return matches == 26;
    }
}
