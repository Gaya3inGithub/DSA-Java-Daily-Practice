import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class TopKFrequentElements {

    public static int[] topKFrequent(int[] nums, int k) {
        if (nums == null) {
            throw new IllegalArgumentException("Array must not be null");
        }

        Map<Integer, Integer> frequencies = new HashMap<>();
        for (int value : nums) {
            frequencies.merge(value, 1, Integer::sum);
        }

        if (k < 0 || k > frequencies.size()) {
            throw new IllegalArgumentException("k must be between 0 and the number of distinct values");
        }

        List<List<Integer>> buckets = new ArrayList<>(nums.length + 1);
        for (int i = 0; i <= nums.length; i++) {
            buckets.add(new ArrayList<>());
        }

        for (Map.Entry<Integer, Integer> entry : frequencies.entrySet()) {
            buckets.get(entry.getValue()).add(entry.getKey());
        }

        int[] result = new int[k];
        int resultIndex = 0;
        for (int frequency = buckets.size() - 1; frequency > 0 && resultIndex < k; frequency--) {
            for (int value : buckets.get(frequency)) {
                result[resultIndex++] = value;
                if (resultIndex == k) {
                    break;
                }
            }
        }

        return result;
    }

    public static void main(String[] args) {
        int[] nums = {1, 1, 1, 2, 2, 3};
        int[] result = topKFrequent(nums, 2);
        System.out.println("Top 2 frequent elements: " + java.util.Arrays.toString(result));
    }
}
