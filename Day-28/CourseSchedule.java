import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.List;
import java.util.Queue;

public class CourseSchedule {

    public static boolean canFinish(int numCourses, int[][] prerequisites) {
        if (numCourses < 0) {
            throw new IllegalArgumentException("Number of courses must not be negative");
        }
        if (prerequisites == null) {
            throw new IllegalArgumentException("Prerequisites must not be null");
        }

        List<List<Integer>> graph = new ArrayList<>(numCourses);
        for (int course = 0; course < numCourses; course++) {
            graph.add(new ArrayList<>());
        }
        int[] inDegree = new int[numCourses];

        for (int[] prerequisite : prerequisites) {
            if (prerequisite == null || prerequisite.length != 2) {
                throw new IllegalArgumentException("Each prerequisite must be a [course, prerequisite] pair");
            }

            int course = prerequisite[0];
            int requiredCourse = prerequisite[1];
            if (course < 0 || course >= numCourses || requiredCourse < 0 || requiredCourse >= numCourses) {
                throw new IllegalArgumentException("Course indices must be between 0 and numCourses - 1");
            }

            graph.get(requiredCourse).add(course);
            inDegree[course]++;
        }

        Queue<Integer> availableCourses = new ArrayDeque<>();
        for (int course = 0; course < numCourses; course++) {
            if (inDegree[course] == 0) {
                availableCourses.add(course);
            }
        }

        int completedCourses = 0;
        while (!availableCourses.isEmpty()) {
            int completed = availableCourses.remove();
            completedCourses++;

            for (int dependentCourse : graph.get(completed)) {
                inDegree[dependentCourse]--;
                if (inDegree[dependentCourse] == 0) {
                    availableCourses.add(dependentCourse);
                }
            }
        }

        return completedCourses == numCourses;
    }

    public static void main(String[] args) {
        int[][] prerequisites = {{1, 0}};
        System.out.println("Can finish all courses: " + canFinish(2, prerequisites));

        int[][] cycle = {{1, 0}, {0, 1}};
        System.out.println("Can finish courses with a cycle: " + canFinish(2, cycle));
    }
}
