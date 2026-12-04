public class KthMissingPositiveNumber {

    public static long findKthPositive(int[] nums, int k) {
        if (nums == null) {
            throw new IllegalArgumentException("Array must not be null");
        }
        if (k <= 0) {
            throw new IllegalArgumentException("k must be positive");
        }

        int left = 0;
        int right = nums.length;

        while (left < right) {
            int middle = left + (right - left) / 2;
            long missingCount = (long) nums[middle] - middle - 1;
            if (missingCount < k) {
                left = middle + 1;
            } else {
                right = middle;
            }
        }

        return (long) left + k;
    }

    public static void main(String[] args) {
        int[] nums = {2, 3, 4, 7, 11};
        int k = 5;
        System.out.println("The " + k + "th missing positive number: " + findKthPositive(nums, k));
    }
}
