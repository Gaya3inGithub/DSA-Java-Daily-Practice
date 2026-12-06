public class KokoEatingBananas {

    public static int minEatingSpeed(int[] piles, int hours) {
        if (piles == null || piles.length == 0) {
            throw new IllegalArgumentException("Piles must not be null or empty");
        }
        if (hours < piles.length) {
            throw new IllegalArgumentException("Hours must be at least the number of piles");
        }

        int maxPile = 0;
        for (int pile : piles) {
            if (pile <= 0) {
                throw new IllegalArgumentException("Pile sizes must be positive");
            }
            maxPile = Math.max(maxPile, pile);
        }

        int left = 1;
        int right = maxPile;
        while (left < right) {
            int speed = left + (right - left) / 2;
            if (canFinish(piles, hours, speed)) {
                right = speed;
            } else {
                left = speed + 1;
            }
        }

        return left;
    }

    private static boolean canFinish(int[] piles, int hours, int speed) {
        long requiredHours = 0;
        for (int pile : piles) {
            requiredHours += (pile + (long) speed - 1) / speed;
            if (requiredHours > hours) {
                return false;
            }
        }
        return true;
    }

    public static void main(String[] args) {
        int[] piles = {3, 6, 7, 11};
        int hours = 8;
        System.out.println("Minimum eating speed: " + minEatingSpeed(piles, hours));
    }
}
