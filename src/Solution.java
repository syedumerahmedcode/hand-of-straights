
import java.util.TreeMap;

public class Solution {
    public boolean isNStraightHand(int[] hand, int groupSize) {
        //if the input size is not an exact multiple of groupsize, then return false
        if (hand.length % groupSize != 0) {
            return false;
        }
        TreeMap<Integer, Integer> cardCounts = new TreeMap<>();
        // Count each card
        for (int card : hand) {
            cardCounts.put(card, cardCounts.getOrDefault(card, 0) + 1);
        }

        //Attempt to form groups
        while (!cardCounts.isEmpty()) {
            // Start with the smallest card
            int first = cardCounts.firstKey();
            for (int i = 0; i < groupSize; i++) {
                int currentCard = first + i;
                if (!cardCounts.containsKey(currentCard)) {
                    //Cannot form a group as the next subsequent number is missing
                    return false;
                }

                // Decrease count or remove card if count is 0
                int count = cardCounts.get(currentCard);
                if (count == 1) {
                    cardCounts.remove(currentCard);
                } else {
                    cardCounts.put(currentCard, count - 1);
                }
            }
        }
        return true;
        
    }

}
