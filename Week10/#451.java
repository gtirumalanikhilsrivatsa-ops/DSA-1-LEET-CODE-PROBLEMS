import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

class Solution {
    public String frequencySort(String s) {
        // 1. Count the frequency of each character
        Map<Character, Integer> freqMap = new HashMap<>();
        int maxFreq = 0;

        for (char c : s.toCharArray()) {
            int freq = freqMap.getOrDefault(c, 0) + 1;
            freqMap.put(c, freq);
            if (freq > maxFreq) {
                maxFreq = freq;
            }
        }

        // 2. Group characters into buckets indexed by their frequency
        @SuppressWarnings("unchecked")
        List<Character>[] buckets = new List[maxFreq + 1];
        for (Map.Entry<Character, Integer> entry : freqMap.entrySet()) {
            int freq = entry.getValue();
            if (buckets[freq] == null) {
                buckets[freq] = new ArrayList<>();
            }
            buckets[freq].add(entry.getKey());
        }

        // 3. Build the result string from highest frequency down to 1
        StringBuilder result = new StringBuilder(s.length());
        for (int freq = maxFreq; freq >= 1; freq--) {
            if (buckets[freq] != null) {
                for (char c : buckets[freq]) {
                    for (int i = 0; i < freq; i++) {
                        result.append(c);
                    }
                }
            }
        }

        return result.toString();
    }
}
