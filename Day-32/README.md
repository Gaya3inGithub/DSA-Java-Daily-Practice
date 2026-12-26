# Day 32 - Coin Change (1D Dynamic Programming)

## Problem

Given an array of coin denominations and a target amount, return the fewest coins needed to make that amount. Each coin denomination may be used unlimited times. If the amount cannot be formed, return `-1`.

## Example

Input: `coins = [1, 2, 5]`, `amount = 11`

Output: `3`

The amount can be formed as `5 + 5 + 1`.

## Approach

Create a one-dimensional array where `minimumCoins[x]` stores the fewest coins needed to form amount `x`. Initialize every amount above zero with an unreachable value and set `minimumCoins[0] = 0`. For each amount, try every coin that does not exceed it and keep the minimum candidate.

The method handles an amount of `0` and impossible amounts. It throws `IllegalArgumentException` for a null coin array, negative amount, or non-positive coin value.

## Complexity

- Time: O(amount * number of coin denominations)
- Extra space: O(amount)

## Run

```bash
javac CoinChange.java
java CoinChange
```

## Java Files

- `CoinChange.java`
- `CoinChange.class`
