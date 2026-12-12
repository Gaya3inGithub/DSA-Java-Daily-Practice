# Day 29 - Course Schedule II (Topological Ordering)

## Problem

There are `numCourses` courses labeled from `0` to `numCourses - 1`. Each prerequisite pair `[course, prerequisite]` means the prerequisite must be completed before the course. Return an order in which all courses can be completed. If it is impossible because the prerequisites contain a cycle, return an empty array.

## Example

Input: `numCourses = 4`, `prerequisites = [[1, 0], [2, 0], [3, 1], [3, 2]]`

Output: `[0, 1, 2, 3]`

Other valid topological orders may also exist.

## Approach

Build a directed graph from each prerequisite to its dependent course and count each course's in-degree. Use Kahn's algorithm: add all zero-in-degree courses to a queue, append each removed course to the result, and reduce the in-degrees of its dependents. If the result contains fewer than `numCourses` courses, a cycle exists and the method returns an empty array.

The method supports zero courses with an empty prerequisite list. It throws `IllegalArgumentException` for negative course counts, null prerequisite input, malformed pairs, or out-of-range course indices.

## Complexity

- Time: O(V + E), where `V` is the number of courses and `E` is the number of prerequisite pairs
- Extra space: O(V + E)

## Run

```bash
javac CourseScheduleII.java
java CourseScheduleII
```

## Java Files

- `CourseScheduleII.java`
- `CourseScheduleII.class`
