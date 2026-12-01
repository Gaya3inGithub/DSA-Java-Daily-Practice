import java.util.ArrayList;
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public class GroupAnagrams {

    public static List<List<String>> groupAnagrams(String[] words) {
        if (words == null) {
            throw new IllegalArgumentException("Words array must not be null");
        }

        Map<String, List<String>> groups = new LinkedHashMap<>();
        for (String word : words) {
            if (word == null) {
                throw new IllegalArgumentException("Words must not contain null");
            }

            int[] sortedCodePoints = word.codePoints().toArray();
            Arrays.sort(sortedCodePoints);
            String key = Arrays.toString(sortedCodePoints);
            groups.computeIfAbsent(key, ignored -> new ArrayList<>()).add(word);
        }

        return new ArrayList<>(groups.values());
    }

    public static void main(String[] args) {
        String[] words = {"eat", "tea", "tan", "ate", "nat", "bat"};
        System.out.println(groupAnagrams(words));
    }
}
