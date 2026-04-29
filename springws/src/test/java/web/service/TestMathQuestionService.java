package web.service;

import org.junit.Assert;
import org.junit.Test;

/**
 * Unit test class for MathQuestionService
 * Covers valid cases and invalid/empty input cases
 */
public class TestMathQuestionService {

    // ========================= Q1 Addition Test Cases =========================
    /**
     * Test valid addition with correct numbers
     */
    @Test
    public void testQ1ValidAddition() {
        Double result = MathQuestionService.q1Addition("1", "2");
        Assert.assertEquals(3.0, result, 0.001);
    }

    /**
     * Test addition when first parameter is empty
     */
    @Test
    public void testQ1Number1Empty() {
        Double result = MathQuestionService.q1Addition("", "2");
        Assert.assertNull(result);
    }

    /**
     * Test addition when second parameter is empty
     */
    @Test
    public void testQ1Number2Empty() {
        Double result = MathQuestionService.q1Addition("5", "");
        Assert.assertNull(result);
    }

    /**
     * Test addition with non-numeric invalid input
     */
    @Test
    public void testQ1InvalidInput() {
        Double result = MathQuestionService.q1Addition("abc", "3");
        Assert.assertNull(result);
    }

    // ========================= Q2 Subtraction Test Cases =========================
    /**
     * Test valid subtraction with correct numbers
     */
    @Test
    public void testQ2ValidSubtraction() {
        Double result = MathQuestionService.q2Subtraction("10", "4");
        Assert.assertEquals(6.0, result, 0.001);
    }

    /**
     * Test subtraction with empty input
     */
    @Test
    public void testQ2EmptyInput() {
        Double result = MathQuestionService.q2Subtraction("", "3");
        Assert.assertNull(result);
    }

    // ========================= Q3 Multiplication Test Cases =========================
    /**
     * Test valid multiplication with correct numbers
     */
    @Test
    public void testQ3ValidMultiplication() {
        Double result = MathQuestionService.q3Multiplication("3", "4");
        Assert.assertEquals(12.0, result, 0.001);
    }

    /**
     * Test multiplication with non-numeric invalid input
     */
    @Test
    public void testQ3InvalidInput() {
        Double result = MathQuestionService.q3Multiplication("test", "5");
        Assert.assertNull(result);
    }
}