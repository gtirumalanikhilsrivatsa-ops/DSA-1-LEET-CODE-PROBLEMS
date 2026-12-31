import java.util.HashMap;
import java.util.Map;

class Solution {
    public int totalFruit(int[] fruits) {
        Map<Integer, Integer> basket = new HashMap<>();
        int left = 0;
        int maxFruits = 0;

        for (int right = 0; right < fruits.length; right++) {
            int current = fruits[right];
            basket.put(current, basket.getOrDefault(current, 0) + 1);

            // Shrink window until we have at most 2 distinct fruit types
            while (basket.size() > 2) {
                int leftFruit = fruits[left];
                int count = basket.get(leftFruit) - 1;
                if (count == 0) {
                    basket.remove(leftFruit);
                } else {
                    basket.put(leftFruit, count);
                }
                left++;
            }

            maxFruits = Math.max(maxFruits, right - left + 1);
        }

        return maxFruits;
    }
}
