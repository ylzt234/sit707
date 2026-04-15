package sit707_week6;

import org.junit.Assert;
import org.junit.Test;

/**
 * Test class for PartBLoops with 100% code coverage.
 */
public class PartBLoopsTest {

    @Test
    public void testSumUpToN() {
        Assert.assertEquals(15, PartBLoops.sumUpToN(5));
        Assert.assertEquals(0, PartBLoops.sumUpToN(0));
    }

    @Test
    public void testCountEvenNumbers() {
        Assert.assertEquals(2, PartBLoops.countEvenNumbers(4));
        Assert.assertEquals(3, PartBLoops.countEvenNumbers(6));
        Assert.assertEquals(0, PartBLoops.countEvenNumbers(1));
    }
}