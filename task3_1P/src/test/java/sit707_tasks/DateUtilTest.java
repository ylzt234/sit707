package sit707_tasks;

import java.util.Random;

import org.junit.Assert;
import org.junit.Test;
import static org.junit.Assert.*;
import java.util.Random;

/**
 * @author Ahsan Habib
 */
public class DateUtilTest {
	
	@Test
	public void testStudentIdentity() {
		String studentId = "219453711";
		Assert.assertNotNull("Student ID is", studentId);
	}

	@Test
	public void testStudentName() {
		String studentName = "zitian li";
		Assert.assertNotNull("Student name is ", studentName);
	}

	@Test
	public void testMaxJanuary31ShouldIncrementToFebruary1() {
		// January max boundary area: max+1
		DateUtil date = new DateUtil(31, 1, 2024);
        System.out.println("january31ShouldIncrementToFebruary1 > " + date);
        date.increment();
        System.out.println(date);
        Assert.assertEquals(2, date.getMonth());
        Assert.assertEquals(1, date.getDay());
	}
	
	@Test
	public void testMaxJanuary31ShouldDecrementToJanuary30() {
		// January max boundary area: max-1
		DateUtil date = new DateUtil(31, 1, 2024);
        System.out.println("january31ShouldDecrementToJanuary30 > " + date);
        date.decrement();
        System.out.println(date);
        Assert.assertEquals(30, date.getDay());
        Assert.assertEquals(1, date.getMonth());
	}
	
	@Test
	public void testNominalJanuary() {
		int rand_day_1_to_31 = 1 + new Random().nextInt(31);
        DateUtil date = new DateUtil(rand_day_1_to_31, 1, 2024);
        System.out.println("testJanuaryNominal > " + date);
        date.increment();
        System.out.println(date);
	}
	
	/*
	 * Complete below test cases.
	 */
	
	@Test
	public void testMinJanuary1ShouldIncrementToJanuary2() {
		DateUtil date = new DateUtil(1, 1, 2024);
	    System.out.println("january1ShouldIncrementToJanuary2 > " + date);
	    date.increment();
	    System.out.println(date);
	    Assert.assertEquals(1, date.getMonth());
	    Assert.assertEquals(2, date.getDay());
	    Assert.assertEquals(2024, date.getYear());
	}
	
	@Test
	public void testMinJanuary1ShouldDecrementToDecember31() {
		DateUtil date = new DateUtil(1, 1, 2024);
	    System.out.println("january1ShouldDecrementToDecember31 > " + date);
	    date.decrement();
	    System.out.println(date);
	    Assert.assertEquals(12, date.getMonth());
	    Assert.assertEquals(31, date.getDay());
	    Assert.assertEquals(2023, date.getYear());
	}
	
	/*
	 * Write tests for rest months of year 2024.
	 */
	@Test public void test1A_Prev() {
        DateUtil d = new DateUtil(1,6,1994); d.decrement();
        assertEquals(31, d.getDay()); assertEquals(5, d.getMonth()); assertEquals(1994, d.getYear());
    }
    @Test public void test2A_Prev() {
        DateUtil d = new DateUtil(2,6,1994); d.decrement();
        assertEquals(1, d.getDay()); assertEquals(6, d.getMonth()); assertEquals(1994, d.getYear());
    }
    @Test public void test3A_Prev() {
        DateUtil d = new DateUtil(15,6,1994); d.decrement();
        assertEquals(14, d.getDay()); assertEquals(6, d.getMonth()); assertEquals(1994, d.getYear());
    }
    @Test public void test4A_Prev() {
        DateUtil d = new DateUtil(30,6,1994); d.decrement();
        assertEquals(29, d.getDay()); assertEquals(6, d.getMonth()); assertEquals(1994, d.getYear());
    }
    @Test public void test6A_Prev() {
        DateUtil d = new DateUtil(15,1,1994); d.decrement();
        assertEquals(14, d.getDay()); assertEquals(1, d.getMonth()); assertEquals(1994, d.getYear());
    }
    @Test public void test7A_Prev() {
        DateUtil d = new DateUtil(15,2,1994); d.decrement();
        assertEquals(14, d.getDay()); assertEquals(2, d.getMonth()); assertEquals(1994, d.getYear());
    }
    @Test public void test8A_Prev() {
        DateUtil d = new DateUtil(15,11,1994); d.decrement();
        assertEquals(14, d.getDay()); assertEquals(11, d.getMonth()); assertEquals(1994, d.getYear());
    }
    @Test public void test9A_Prev() {
        DateUtil d = new DateUtil(15,12,1994); d.decrement();
        assertEquals(14, d.getDay()); assertEquals(12, d.getMonth()); assertEquals(1994, d.getYear());
    }
    @Test public void test10A_Prev() {
        DateUtil d = new DateUtil(15,6,1700); d.decrement();
        assertEquals(14, d.getDay()); assertEquals(6, d.getMonth()); assertEquals(1700, d.getYear());
    }
    @Test public void test11A_Prev() {
        DateUtil d = new DateUtil(15,6,1701); d.decrement();
        assertEquals(14, d.getDay()); assertEquals(6, d.getMonth()); assertEquals(1701, d.getYear());
    }
    @Test public void test12A_Prev() {
        DateUtil d = new DateUtil(15,6,2023); d.decrement();
        assertEquals(14, d.getDay()); assertEquals(6, d.getMonth()); assertEquals(2023, d.getYear());
    }
    @Test public void test13A_Prev() {
        DateUtil d = new DateUtil(15,6,2024); d.decrement();
        assertEquals(14, d.getDay()); assertEquals(6, d.getMonth()); assertEquals(2024, d.getYear());
    }

    @Test public void test1B_Next() {
        DateUtil d = new DateUtil(1,6,1994); d.increment();
        assertEquals(2, d.getDay()); assertEquals(6, d.getMonth()); assertEquals(1994, d.getYear());
    }
    @Test public void test2B_Next() {
        DateUtil d = new DateUtil(2,6,1994); d.increment();
        assertEquals(3, d.getDay()); assertEquals(6, d.getMonth()); assertEquals(1994, d.getYear());
    }
    @Test public void test3B_Next() {
        DateUtil d = new DateUtil(15,6,1994); d.increment();
        assertEquals(16, d.getDay()); assertEquals(6, d.getMonth()); assertEquals(1994, d.getYear());
    }
    @Test public void test4B_Next() {
        DateUtil d = new DateUtil(30,6,1994); d.increment();
        assertEquals(1, d.getDay()); assertEquals(7, d.getMonth()); assertEquals(1994, d.getYear());
    }
    @Test public void test6B_Next() {
        DateUtil d = new DateUtil(15,1,1994); d.increment();
        assertEquals(16, d.getDay()); assertEquals(1, d.getMonth()); assertEquals(1994, d.getYear());
    }
    @Test public void test7B_Next() {
        DateUtil d = new DateUtil(15,2,1994); d.increment();
        assertEquals(16, d.getDay()); assertEquals(2, d.getMonth()); assertEquals(1994, d.getYear());
    }
    @Test public void test8B_Next() {
        DateUtil d = new DateUtil(15,11,1994); d.increment();
        assertEquals(16, d.getDay()); assertEquals(11, d.getMonth()); assertEquals(1994, d.getYear());
    }
    @Test public void test9B_Next() {
        DateUtil d = new DateUtil(15,12,1994); d.increment();
        assertEquals(16, d.getDay()); assertEquals(12, d.getMonth()); assertEquals(1994, d.getYear());
    }
    @Test public void test10B_Next() {
        DateUtil d = new DateUtil(15,6,1700); d.increment();
        assertEquals(16, d.getDay()); assertEquals(6, d.getMonth()); assertEquals(1700, d.getYear());
    }
    @Test public void test11B_Next() {
        DateUtil d = new DateUtil(15,6,1701); d.increment();
        assertEquals(16, d.getDay()); assertEquals(6, d.getMonth()); assertEquals(1701, d.getYear());
    }
    @Test public void test12B_Next() {
        DateUtil d = new DateUtil(15,6,2023); d.increment();
        assertEquals(16, d.getDay()); assertEquals(6, d.getMonth()); assertEquals(2023, d.getYear());
    }
    @Test public void test13B_Next() {
        DateUtil d = new DateUtil(15,6,2024); d.increment();
        assertEquals(16, d.getDay()); assertEquals(6, d.getMonth()); assertEquals(2024, d.getYear());
    }

    @Test
    public void testLeapYearFeb28Next() {
        DateUtil date = new DateUtil(28, 2, 2024);
        date.increment();
        assertEquals(29, date.getDay());
        assertEquals(2, date.getMonth());
        assertEquals(2024, date.getYear());
    }

    @Test
    public void testLeapYearFeb29Next() {
        DateUtil date = new DateUtil(29, 2, 2024);
        date.increment();
        assertEquals(1, date.getDay());
        assertEquals(3, date.getMonth());
        assertEquals(2024, date.getYear());
    }

    @Test
    public void testNonLeapYearFeb28Next() {
        DateUtil date = new DateUtil(28, 2, 1994);
        date.increment();
        assertEquals(1, date.getDay());
        assertEquals(3, date.getMonth());
        assertEquals(1994, date.getYear());
    }

    @Test
    public void testLeapYearFeb1Prev() {
        DateUtil date = new DateUtil(1, 2, 2024);
        date.decrement();
        assertEquals(31, date.getDay());
        assertEquals(1, date.getMonth());
        assertEquals(2024, date.getYear());
    }
}