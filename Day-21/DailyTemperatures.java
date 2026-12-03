import java.util.Arrays;

public class DailyTemperatures {

    public static int[] daysUntilWarmer(int[] temperatures) {
        if (temperatures == null) {
            throw new IllegalArgumentException("Temperatures array must not be null");
        }

        int[] days = new int[temperatures.length];
        int[] stack = new int[temperatures.length];
        int stackSize = 0;

        for (int day = 0; day < temperatures.length; day++) {
            while (stackSize > 0 && temperatures[day] > temperatures[stack[stackSize - 1]]) {
                int previousDay = stack[--stackSize];
                days[previousDay] = day - previousDay;
            }
            stack[stackSize++] = day;
        }

        return days;
    }

    public static void main(String[] args) {
        int[] temperatures = {73, 74, 75, 71, 69, 72, 76, 73};
        System.out.println(Arrays.toString(daysUntilWarmer(temperatures)));
    }
}
