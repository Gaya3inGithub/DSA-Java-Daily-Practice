# Day 28 - Course Schedule (Cycle Detection & Topological Sort)

## Problem

There are `numCourses` courses labeled from `0` to `numCourses - 1`. Each prerequisite pair `[course, prerequisite]` means the prerequisite course must be completed before the course. Return whether it is possible to finish all courses.

## Example

Input: `numCourses = 2`, `prerequisites = [[1, 0]]`

Output: `true`

Course `0` can be completed before course `1`.

If `prerequisites = [[1, 0], [0, 1]]`, the output is `false` because the prerequisites form a cycle.

## Approach

Build a directed graph from each prerequisite to the course that depends on it. Track each course's in-degree, then use Kahn's algorithm: enqueue all courses with in-degree zero, complete them one by one, and reduce the in-degrees of their dependent courses. If the number completed equals `numCourses`, the graph has no cycle and all courses can be finished; otherwise, a cycle prevents completion.

The method supports zero courses with an empty prerequisite list. It throws `IllegalArgumentException` for negative course counts, null prerequisite input, malformed pairs, or out-of-range course indices.

## Complexity

- Time: O(V + E), where `V` is the number of courses and `E` is the number of prerequisite pairs
- Extra space: O(V + E)

## Run

```bash
javac CourseSchedule.java
java CourseSchedule
```

## Java Files

- `CourseSchedule.java`
- `CourseSchedule.class`
