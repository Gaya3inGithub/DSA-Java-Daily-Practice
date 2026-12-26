import java.util.Arrays;

public class CoinChange {

    public static int coinChange(int[] coins, int amount) {
        if (coins == null) {
            throw new IllegalArgumentException("Coins must not be null");
        }
        if (amount < 0) {
            throw new IllegalArgumentException("Amount must not be negative");
        }

        int[] minimumCoins = new int[amount + 1];
        Arrays.fill(minimumCoins, amount + 1);
        minimumCoins[0] = 0;

        for (int coin : coins) {
            if (coin <= 0) {
                throw new IllegalArgumentException("Coin values must be positive");
            }
        }

        for (int currentAmount = 1; currentAmount <= amount; currentAmount++) {
            for (int coin : coins) {
                if (coin <= currentAmount) {
                    minimumCoins[currentAmount] =
                            Math.min(minimumCoins[currentAmount],
                                    minimumCoins[currentAmount - coin] + 1);
                }
            }
        }

        return minimumCoins[amount] == amount + 1 ? -1 : minimumCoins[amount];
    }

    public static void main(String[] args) {
        int[] coins = {1, 2, 5};
        int amount = 11;
        System.out.println("Minimum coins: " + coinChange(coins, amount));
    }
}
