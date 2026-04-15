package sit707_week6;

/**
 * Part B: Two functions with loops for code coverage practice.
 */
public class PartBLoops {

    /**
     * Calculates sum from 1 to n using a for loop (simple loop body).
     * @param n upper limit
     * @return sum of integers
     */
    public static int sumUpToN(int n) {
        int sum = 0;
        for (int i = 1; i <= n; i++) {
            sum += i;
        }
        return sum;
    }

    /**
     * Counts even numbers from 1 to n using while loop with inner condition.
     * @param n upper limit
     * @return count of even numbers
     */
    public static int countEvenNumbers(int n) {
        int count = 0;
        int current = 1;
        while (current <= n) {
            if (current % 2 == 0) {
                count++;
            }
            current++;
        }
        return count;
    }
}