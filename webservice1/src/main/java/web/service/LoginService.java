package web.service;

import java.text.ParseException;
import java.text.SimpleDateFormat;
import java.util.Date;

public class LoginService {

    // Updated login method with full validation
    public static boolean login(String username, String password, String dob) {
        // 1. Validate input is not null/empty
        if (username == null || username.trim().isEmpty() ||
            password == null || password.trim().isEmpty() ||
            dob == null || dob.trim().isEmpty()) {
            return false;
        }

        // 2. Validate DOB format (yyyy-mm-dd)
        SimpleDateFormat sdf = new SimpleDateFormat("yyyy-MM-dd");
        sdf.setLenient(false); // Strict parsing
        Date parsedDob;
        try {
            parsedDob = sdf.parse(dob);
        } catch (ParseException e) {
            return false; // Invalid date format
        }

        // 3. Example user data (replace with your logic)
        // Valid user: username = "ahsan", password = "ahsan_pass", dob = "1990-01-01"
        boolean isUserValid = "ahsan".equals(username.trim()) &&
                             "ahsan_pass".equals(password.trim()) &&
                             "1990-01-01".equals(dob.trim());

        return isUserValid;
    }
}