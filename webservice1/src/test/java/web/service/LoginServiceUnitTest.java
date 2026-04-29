package web.service;

import static org.junit.Assert.*;
import org.junit.Test;

public class LoginServiceUnitTest {

    // Valid credentials
    private static final String VALID_USER = "ahsan";
    private static final String VALID_PASS = "ahsan_pass";
    private static final String VALID_DOB = "1990-01-01";

    @Test
    public void testLogin_AllValid() {
        assertTrue(LoginService.login(VALID_USER, VALID_PASS, VALID_DOB));
    }

    @Test
    public void testLogin_InvalidUsername() {
        assertFalse(LoginService.login("wrongUser", VALID_PASS, VALID_DOB));
    }

    @Test
    public void testLogin_InvalidPassword() {
        assertFalse(LoginService.login(VALID_USER, "wrongPass", VALID_DOB));
    }

    @Test
    public void testLogin_InvalidDob() {
        assertFalse(LoginService.login(VALID_USER, VALID_PASS, "2000-12-31"));
    }

    @Test
    public void testLogin_InvalidDobFormat() {
        assertFalse(LoginService.login(VALID_USER, VALID_PASS, "01-01-1990")); // wrong format
    }

    @Test
    public void testLogin_EmptyUsername() {
        assertFalse(LoginService.login("", VALID_PASS, VALID_DOB));
    }

    @Test
    public void testLogin_NullPassword() {
        assertFalse(LoginService.login(VALID_USER, null, VALID_DOB));
    }

    @Test
    public void testLogin_NullDob() {
        assertFalse(LoginService.login(VALID_USER, VALID_PASS, null));
    }

    @Test
    public void testLogin_EmptyAllFields() {
        assertFalse(LoginService.login("", "", ""));
    }
}