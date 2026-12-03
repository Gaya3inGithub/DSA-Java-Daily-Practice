# Day 21 - Daily Temperatures (Monotonic Stack)

## Problem

Given an array `temperatures` where `temperatures[i]` is the temperature on day `i`, return an array `days` where `days[i]` is the number of days until a warmer temperature. If no later day is warmer, `days[i]` is `0`.

## Example

Input: `[73, 74, 75, 71, 69, 72, 76, 73]`

Output: `[1, 1, 4, 2, 1, 1, 0, 0]`

## Approach

Use a monotonic decreasing stack of day indices. When the current temperature is warmer than the temperature at the top index, pop that earlier day and record the difference in indices. Each day is pushed and popped at most once.

The method returns an empty result for an empty array and throws `IllegalArgumentException` for a null input.

## Complexity

- Time: O(n)
- Extra space: O(n)

## Run

```bash
javac DailyTemperatures.java
java DailyTemperatures
```

## Java Files

- `DailyTemperatures.java`
- `DailyTemperatures.class`
