# Day 24 - Koko Eating Bananas (Binary Search on Answer)

## Problem

Koko has `piles` of bananas and `hours` hours before the guards return. At an integer eating speed `k` bananas per hour, she chooses one pile each hour and eats up to `k` bananas from it. If the pile has fewer than `k` bananas, she eats the whole pile and does not eat another pile that hour.

Given the pile sizes and `hours`, return the minimum integer speed that lets Koko finish all the bananas in time.

## Example

Input: `piles = [3, 6, 7, 11]`, `hours = 8`

Output: `4`

## Approach

Binary search the possible speed from `1` to the largest pile. For a candidate speed, calculate the hours needed for each pile using ceiling division. If Koko can finish within the limit, try a lower speed; otherwise, search higher.

The method requires positive pile sizes and at least one hour per pile; invalid input throws `IllegalArgumentException`. The hour calculation uses `long` to avoid overflow.

## Complexity

- Time: O(n log m), where `m` is the largest pile
- Extra space: O(1)

## Run

```bash
javac KokoEatingBananas.java
java KokoEatingBananas
```

## Java Files

- `KokoEatingBananas.java`
- `KokoEatingBananas.class`
