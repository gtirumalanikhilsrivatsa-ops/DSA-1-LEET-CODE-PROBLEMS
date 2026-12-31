import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public List<Integer> findSubstring(String s, String[] words) {
        List<Integer> result = new ArrayList<>();
        if (s == null || words == null || words.length == 0) {
            return result;
        }

        int wordLen = words[0].length();
        int wordCount = words.length;
        int totalLen = wordLen * wordCount;
        int n = s.length();

        if (n < totalLen) {
            return result;
        }

        Map<String, Integer> targetCount = new HashMap<>();
        for (String w : words) {
            targetCount.put(w, targetCount.getOrDefault(w, 0) + 1);
        }

        // Only wordLen starting offsets are needed to cover all word-aligned boundaries
        for (int offset = 0; offset < wordLen; offset++) {
            Map<String, Integer> windowCount = new HashMap<>();
            int left = offset;
            int matchedWords = 0;

            for (int right = offset; right + wordLen <= n; right += wordLen) {
                String word = s.substring(right, right + wordLen);

                if (!targetCount.containsKey(word)) {
                    // Reset window on an irrelevant word
                    windowCount.clear();
                    matchedWords = 0;
                    left = right + wordLen;
                    continue;
                }

                windowCount.put(word, windowCount.getOrDefault(word, 0) + 1);
                matchedWords++;

                // Shrink from the left if this word appears more times than allowed
                while (windowCount.get(word) > targetCount.get(word)) {
                    String leftWord = s.substring(left, left + wordLen);
                    windowCount.put(leftWord, windowCount.get(leftWord) - 1);
                    matchedWords--;
                    left += wordLen;
                }

                if (matchedWords == wordCount) {
                    result.add(left);

                    // Slide by one word to continue searching for overlapping matches
                    String leftWord = s.substring(left, left + wordLen);
                    windowCount.put(leftWord, windowCount.get(leftWord) - 1);
                    matchedWords--;
                    left += wordLen;
                }
            }
        }

        return result;
    }
}
