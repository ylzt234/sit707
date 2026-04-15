package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

/**
 * Test class for WeatherAndMathUtils with full code coverage.
 */
public class WeatherAndMathUtilsTest {

    private final String STUDENT_ID = "219453711";
    private final String STUDENT_NAME = "zitian li";

    @Test
    public void testStudentIdentity() {
        Assert.assertNotNull("Student ID is not null", STUDENT_ID);
    }

    @Test
    public void testStudentName() {
        Assert.assertNotNull("Student name is not null", STUDENT_NAME);
    }

    // Test negative input throws exception
    @Test(expected = IllegalArgumentException.class)
    public void testNegativeInputsThrowException() {
        WeatherAndMathUtils.weatherAdvice(-5, 10);
    }

    // Test dangerous condition: high wind speed
    @Test
    public void testDangerousHighWind() {
        Assert.assertEquals("DANGEROUS", WeatherAndMathUtils.weatherAdvice(75.0, 0.0));
    }

    // Test dangerous condition: heavy rainfall
    @Test
    public void testDangerousHeavyRain() {
        Assert.assertEquals("DANGEROUS", WeatherAndMathUtils.weatherAdvice(0.0, 7.0));
    }

    // Test dangerous condition: combined wind and rain
    @Test
    public void testDangerousCombination() {
        Assert.assertEquals("DANGEROUS", WeatherAndMathUtils.weatherAdvice(50.0, 5.0));
    }

    // Test warning condition: high wind only
    @Test
    public void testWarningHighWind() {
        Assert.assertEquals("WARNING", WeatherAndMathUtils.weatherAdvice(50.0, 0.0));
    }

    // Test warning condition: moderate rain only
    @Test
    public void testWarningModerateRain() {
        Assert.assertEquals("WARNING", WeatherAndMathUtils.weatherAdvice(0.0, 5.0));
    }

    // Test normal weather condition
    @Test
    public void testAllClearWeather() {
        Assert.assertEquals("ALL CLEAR", WeatherAndMathUtils.weatherAdvice(20.0, 2.0));
    }

    // Test even number check
    @Test
    public void testEvenNumber() {
        Assert.assertTrue(WeatherAndMathUtils.isEven(8));
    }

    // Test odd number check
    @Test
    public void testOddNumber() {
        Assert.assertFalse(WeatherAndMathUtils.isEven(7));
    }

    // Test valid prime numbers
    @Test
    public void testPrimeNumbers() {
        Assert.assertTrue(WeatherAndMathUtils.isPrime(2));
        Assert.assertTrue(WeatherAndMathUtils.isPrime(13));
    }

    // Test non-prime numbers (less than 2)
    @Test
    public void testNonPrimeSmallNumbers() {
        Assert.assertFalse(WeatherAndMathUtils.isPrime(0));
        Assert.assertFalse(WeatherAndMathUtils.isPrime(1));
        Assert.assertFalse(WeatherAndMathUtils.isPrime(-4));
    }

    // Test composite non-prime numbers
    @Test
    public void testCompositeNumbers() {
        Assert.assertFalse(WeatherAndMathUtils.isPrime(9));
        Assert.assertFalse(WeatherAndMathUtils.isPrime(12));
    }
}