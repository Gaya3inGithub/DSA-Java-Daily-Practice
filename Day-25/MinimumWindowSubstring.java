import java.util.HashMap;
import java.util.Map;

public class MinimumWindowSubstring {

    public static String minWindow(String source, String target) {
        if (source == null || target == null || target.isEmpty() || source.length() < target.length()) {
            return "";
        }

        Map<Character, Integer> needed = new HashMap<>();
        for (int i = 0; i < target.length(); i++) {
            char character = target.charAt(i);
            needed.merge(character, 1, Integer::sum);
        }

        int remaining = target.length();
        int left = 0;
        int bestStart = 0;
        int bestLength = Integer.MAX_VALUE;

        for (int right = 0; right < source.length(); right++) {
            char current = source.charAt(right);
            Integer count = needed.get(current);
            if (count != null) {
                if (count > 0) {
                    remaining--;
                }
                needed.put(current, count - 1);
            }

            while (remaining == 0) {
                int windowLength = right - left + 1;
                if (windowLength < bestLength) {
                    bestStart = left;
                    bestLength = windowLength;
                }

                char leaving = source.charAt(left++);
                Integer leavingCount = needed.get(leaving);
                if (leavingCount != null) {
                    needed.put(leaving, leavingCount + 1);
                    if (leavingCount == 0) {
                        remaining++;
                    }
                }
            }
        }

        return bestLength == Integer.MAX_VALUE
                ? ""
                : source.substring(bestStart, bestStart + bestLength);
    }

    public static void main(String[] args) {
        String source = "ADOBECODEBANC";
        String target = "ABC";
        System.out.println("Minimum window: " + minWindow(source, target));
    }
}
