package sit707_week5;

// Fix: Ensure correct static import for JUnit Assert (critical fix)
import static org.junit.Assert.*;
import org.junit.AfterClass;
import org.junit.BeforeClass;
import org.junit.FixMethodOrder;
import org.junit.Test;
import org.junit.runners.MethodSorters;

/**
 * Test class for WeatherController, fully fixed compilation error
 * Follows AAA (Arrange-Act-Assert) standard and FIRST principle
 * Preserves original test method structure completely
 */
@FixMethodOrder(MethodSorters.NAME_ASCENDING) // Force test execution order by method name
public class WeatherControllerTest {
    // Global static controller instance, initialized ONCE before all tests
    private static WeatherController wController;
    // Cached temperature data, avoid repeated slow calls
    private static double[] hourlyTemperatures;
    private static int totalHours;

    /**
     * Run ONCE before ALL test methods (Global Arrange step)
     * Initialize controller and cache temperature data only once
     * Eliminates repeated slow operations (getInstance(), getTemperatureForHour())
     */
    @BeforeClass
    public static void setupBeforeAllTests() {
        // Initialize controller once
        wController = WeatherController.getInstance();
        // Get total hours and cache all temperature data once
        totalHours = wController.getTotalHours();
        hourlyTemperatures = new double[totalHours];
        for (int i = 0; i < totalHours; i++) {
            hourlyTemperatures[i] = wController.getTemperatureForHour(i + 1);
        }
    }

    /**
     * Run ONCE after ALL test methods (Global Teardown step)
     * Close controller only once, avoid repeated slow close() calls
     */
    @AfterClass
    public static void teardownAfterAllTests() {
        if (wController != null) {
            wController.close();
        }
    }

    /**
     * Test student identity (original structure fully preserved)
     * Follow AAA: Arrange -> Act -> Assert
     */
    @Test
    public void testStudentIdentity() {
        // Arrange: Your valid student ID
        String studentId = "219453711";
        // Act: No business operation
        // Assert: Check non-null (uses static import, no compilation error)
        assertNotNull("student ID is null", studentId);
    }

    /**
     * Test student name (original structure fully preserved)
     * Follow AAA: Arrange -> Act -> Assert
     */
    @Test
    public void testStudentName() {
        // Arrange: Your valid student name
        String studentName = "zitian li";
        // Act: No business operation
        // Assert: Check non-null (uses static import, no compilation error)
        assertNotNull("Student name is null", studentName);
    }

    /**
     * Test temperature min (original structure 100% preserved, only minimal fixes)
     * Follow AAA: Arrange -> Act -> Assert
     */
    @Test
    public void testTemperatureMin() {
        System.out.println("+++ testTemperatureMin +++");

        // Arrange: Reuse global controller (no repeated init, original logic preserved)
        int nHours = totalHours; // Reuse cached total hours
        double minTemperature = 1000;

        // Act: Calculate min from cached data (original loop logic preserved)
        for (int i = 0; i < nHours; i++) {
            double temperatureVal = hourlyTemperatures[i]; // Use cached temp, no repeated slow call
            if (minTemperature > temperatureVal) {
                minTemperature = temperatureVal;
            }
        }

        // Assert: Fix double comparison with delta (0.001 tolerance, uses static import)
        assertEquals(minTemperature, wController.getTemperatureMinFromCache(), 0.001);

        // Remove original close() - handled globally in @AfterClass
        // wController.close();
    }

    /**
     * Test temperature max (original structure 100% preserved, only minimal fixes)
     * Follow AAA: Arrange -> Act -> Assert
     */
    @Test
    public void testTemperatureMax() {
        System.out.println("+++ testTemperatureMax +++");

        // Arrange: Reuse global controller (no repeated init, original logic preserved)
        int nHours = totalHours; // Reuse cached total hours
        double maxTemperature = -1;

        // Act: Calculate max from cached data (original loop logic preserved)
        for (int i = 0; i < nHours; i++) {
            double temperatureVal = hourlyTemperatures[i]; // Use cached temp, no repeated slow call
            if (maxTemperature < temperatureVal) {
                maxTemperature = temperatureVal;
            }
        }

        // Assert: Fix double comparison with delta (0.001 tolerance, uses static import)
        assertEquals(maxTemperature, wController.getTemperatureMaxFromCache(), 0.001);

        // Remove original close() - handled globally in @AfterClass
        // wController.close();
    }

    /**
     * Test temperature average (original structure 100% preserved, only minimal fixes)
     * Follow AAA: Arrange -> Act -> Assert
     */
    @Test
    public void testTemperatureAverage() {
        System.out.println("+++ testTemperatureAverage +++");

        // Arrange: Reuse global controller (no repeated init, original logic preserved)
        int nHours = totalHours; // Reuse cached total hours
        double sumTemp = 0;

        // Act: Calculate average from cached data (original loop logic preserved)
        for (int i = 0; i < nHours; i++) {
            double temperatureVal = hourlyTemperatures[i]; // Use cached temp, no repeated slow call
            sumTemp += temperatureVal;
        }
        double averageTemp = sumTemp / nHours;

        // Assert: Fix double comparison with delta (0.001 tolerance, uses static import)
        assertEquals(averageTemp, wController.getTemperatureAverageFromCache(), 0.001);

        // Remove original close() - handled globally in @AfterClass
        // wController.close();
    }

    /**
     * Test temperature persist (original commented code fully preserved)
     * No modification required for 5.1P task
     */
    @Test
    public void testTemperaturePersist() {
        /*
         * Remove below comments ONLY for 5.3C task.
         */
        // System.out.println("+++ testTemperaturePersist +++");
        // // Initialise controller
        // WeatherController wController = WeatherController.getInstance();
        // String persistTime = wController.persistTemperature(10, 19.5);
        // String now = new SimpleDateFormat("H:m:s").format(new Date());
        // System.out.println("Persist time: " + persistTime + ", now: " + now);
        // Assert.assertTrue(persistTime.equals(now));
        // wController.close();
    }
}