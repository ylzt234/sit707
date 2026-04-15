package sit707_week6;

/**
 * Utility class containing weather advice logic and math helper functions.
 * @author zitian li
 */
public class WeatherAndMathUtils {
    // Constant thresholds for weather warnings
    public static final double DANGEROUS_WINDSPEED = 70.0;
    public static final double DANGEROUS_RAINFALL = 6.0;
    public static final double CONCERNING_WINDSPEED = 45.0;
    public static final double CONCERNING_RAINFALL = 4.0;

    /**
     * Generates weather alert based on wind speed and precipitation.
     * @param windSpeed wind speed in mph
     * @param precipitation rainfall in inches
     * @return alert level: DANGEROUS, WARNING, ALL CLEAR
     */
    public static String weatherAdvice(double windSpeed, double precipitation) {
        // Validate input values
        if (windSpeed < 0 || precipitation < 0) {
            throw new IllegalArgumentException("Values cannot be negative");
        }

        String advice = "ALL CLEAR";

        // Check dangerous weather conditions
        if (windSpeed > DANGEROUS_WINDSPEED 
                || precipitation > DANGEROUS_RAINFALL
                || (windSpeed > CONCERNING_WINDSPEED && precipitation > CONCERNING_RAINFALL)) {
            advice = "DANGEROUS";
        } 
        // Check warning conditions
        else if (windSpeed > CONCERNING_WINDSPEED || precipitation > CONCERNING_RAINFALL) {
            advice = "WARNING";
        }

        return advice;
    }

    /**
     * Checks if a number is even.
     * @param num integer to check
     * @return true if even, false otherwise
     */
    public static boolean isEven(int num) {
        return num % 2 == 0;
    }

    /**
     * Checks if a number is a prime number.
     * @param num integer to check
     * @return true if prime, false otherwise
     */
    public static boolean isPrime(int num) {
        if (num <= 1) {
            return false;
        }
        for (int i = 2; i <= Math.sqrt(num); i++) {
            if (num % i == 0) {
                return false;
            }
        }
        return true;
    }
}