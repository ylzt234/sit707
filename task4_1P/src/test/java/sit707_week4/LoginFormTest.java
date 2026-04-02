package sit707_week4;

import org.junit.Assert;
import org.junit.Test;

/**
 * Tests functions in LoginForm.
 * @author Ahsan Habib
 */
public class LoginFormTest {

    @Test
    public void testStudentIdentity() {
        String studentId = "219453711";
        Assert.assertNotNull("Student ID is ", studentId);
        System.out.println("✅ Test Passed: testStudentIdentity - Student ID verified");
    }

    @Test
    public void testStudentName() {
        String studentName = "zitian li";
        Assert.assertNotNull("Student name is ", studentName);
        System.out.println("✅ Test Passed: testStudentName - Student name verified");
    }

    /*
     * Test Case 1: Empty username + Empty password
     * Expected: Login failure
     */
    @Test
    public void testFailEmptyUsernameAndEmptyPasswordAndDontCareValCode() {
        LoginStatus status = LoginForm.login(null, null);
        Assert.assertTrue(status.isLoginSuccess() == false);
        System.out.println("✅ Test Passed: Empty username + Empty password → Login failed as expected");
    }

    /*
     * Test Case 2: Empty username + Wrong password
     * Expected: Login failure
     */
    @Test
    public void testFailEmptyUsernameWrongPassword() {
        LoginStatus status = LoginForm.login("", "wrong_pass");
        Assert.assertFalse(status.isLoginSuccess());
        System.out.println("✅ Test Passed: Empty username + Wrong password → Login failed as expected");
    }

    /*
     * Test Case 3: Empty username + Correct password
     * Expected: Login failure
     */
    @Test
    public void testFailEmptyUsernameCorrectPassword() {
        LoginStatus status = LoginForm.login("", "ahsan_pass");
        Assert.assertFalse(status.isLoginSuccess());
        System.out.println("✅ Test Passed: Empty username + Correct password → Login failed as expected");
    }

    /*
     * Test Case 4: Wrong username + Empty password
     * Expected: Login failure
     */
    @Test
    public void testFailWrongUsernameEmptyPassword() {
        LoginStatus status = LoginForm.login("wrong_user", "");
        Assert.assertFalse(status.isLoginSuccess());
        System.out.println("✅ Test Passed: Wrong username + Empty password → Login failed as expected");
    }

    /*
     * Test Case 5: Wrong username + Wrong password
     * Expected: Login failure
     */
    @Test
    public void testFailWrongUsernameWrongPassword() {
        LoginStatus status = LoginForm.login("wrong_user", "wrong_pass");
        Assert.assertFalse(status.isLoginSuccess());
        System.out.println("✅ Test Passed: Wrong username + Wrong password → Login failed as expected");
    }

    /*
     * Test Case 6: Wrong username + Correct password
     * Expected: Login failure
     */
    @Test
    public void testFailWrongUsernameCorrectPassword() {
        LoginStatus status = LoginForm.login("wrong_user", "ahsan_pass");
        Assert.assertFalse(status.isLoginSuccess());
        System.out.println("✅ Test Passed: Wrong username + Correct password → Login failed as expected");
    }

    /*
     * Test Case 7: Correct username + Empty password
     * Expected: Login failure
     */
    @Test
    public void testFailCorrectUsernameEmptyPassword() {
        LoginStatus status = LoginForm.login("ahsan", "");
        Assert.assertFalse(status.isLoginSuccess());
        System.out.println("✅ Test Passed: Correct username + Empty password → Login failed as expected");
    }

    /*
     * Test Case 8: Correct username + Wrong password
     * Expected: Login failure
     */
    @Test
    public void testFailCorrectUsernameWrongPassword() {
        LoginStatus status = LoginForm.login("ahsan", "wrong_pass");
        Assert.assertFalse(status.isLoginSuccess());
        System.out.println("✅ Test Passed: Correct username + Wrong password → Login failed as expected");
    }

    /*
     * Test Case 9: Correct credentials + Empty validation code
     * Expected: Login success, validation code failure
     */
    @Test
    public void testSuccessLoginEmptyValidationCode() {
        LoginStatus status = LoginForm.login("ahsan", "ahsan_pass");
        Assert.assertTrue(status.isLoginSuccess());
        boolean codeValid = LoginForm.validateCode("");
        Assert.assertFalse(codeValid);
        System.out.println("✅ Test Passed: Correct credentials + Empty code → Login success, code validation failed as expected");
    }

    /*
     * Test Case 10: Correct credentials + Wrong validation code
     * Expected: Login success, validation code failure
     */
    @Test
    public void testSuccessLoginWrongValidationCode() {
        LoginStatus status = LoginForm.login("ahsan", "ahsan_pass");
        Assert.assertTrue(status.isLoginSuccess());
        boolean codeValid = LoginForm.validateCode("wrong_123");
        Assert.assertFalse(codeValid);
        System.out.println("✅ Test Passed: Correct credentials + Wrong code → Login success, code validation failed as expected");
    }

    /*
     * Test Case 11: Correct credentials + Correct validation code
     * Expected: Login success, validation code success
     */
    @Test
    public void testSuccessLoginCorrectValidationCode() {
        LoginStatus status = LoginForm.login("ahsan", "ahsan_pass");
        Assert.assertTrue(status.isLoginSuccess());
        boolean codeValid = LoginForm.validateCode("123456");
        Assert.assertTrue(codeValid);
        System.out.println("✅ Test Passed: Correct credentials + Correct code → Login success, code validation success as expected");
    }
}
