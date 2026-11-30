import java.util.HashSet;
import java.util.Set;

public class LongestConsecutiveSequence {

    public static int longestConsecutive(int[] nums) {
        if (nums == null || nums.length == 0) {
            return 0;
        }

        Set<Integer> values = new HashSet<>();
        for (int value : nums) {
            values.add(value);
        }

        int longestLength = 0;
        for (int value : values) {
            if (value != Integer.MIN_VALUE && values.contains(value - 1)) {
                continue;
            }

            int currentLength = 1;
            long nextValue = (long) value + 1;
            while (nextValue <= Integer.MAX_VALUE && values.contains((int) nextValue)) {
                currentLength++;
                nextValue++;
            }

            longestLength = Math.max(longestLength, currentLength);
        }

        return longestLength;
    }

    public static void main(String[] args) {
        int[] nums = {100, 4, 200, 1, 3, 2};
        System.out.println("Longest consecutive sequence length: " + longestConsecutive(nums));
    }
}
