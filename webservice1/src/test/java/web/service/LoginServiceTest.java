// src/test/java/web/service/LoginServiceTest.java
package web.service;

import org.junit.Assert;
import org.junit.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LoginServiceTest {

    private void sleep(long sec) {
        try {
            Thread.sleep(sec * 1000);
        } catch (InterruptedException e) {
            e.printStackTrace();
        }
    }

    // Helper method to perform login and return page title
    private String performLogin(String username, String password, String dob) {
        // Set Chrome driver path (update to your path)
    	System.setProperty("webdriver.chrome.driver", "C:\\chromedriver-win64\\chromedriver.exe");

        WebDriver driver = new ChromeDriver();
        try {
            
        	driver.navigate().to("file:///C:\\707 tasks\\pages\\login.html");
            sleep(2);

            // Fill username
            WebElement ele = driver.findElement(By.id("username"));
            ele.clear();
            ele.sendKeys(username);

            // Fill password
            ele = driver.findElement(By.id("passwd"));
            ele.clear();
            ele.sendKeys(password);

            // Fill DOB
            ele = driver.findElement(By.id("dob"));
            ele.clear();
            ele.sendKeys(dob);

            // Submit form
            ele = driver.findElement(By.cssSelector("[type=submit]"));
            ele.submit();
            sleep(3);

            return driver.getTitle();
        } finally {
            driver.quit();
        }
    }

    @Test
    public void testLoginSuccess_ValidCredentials() {
        String title = performLogin("ahsan", "ahsan_pass", "1990-01-01");
        System.out.println("Title (Success Test): " + title);
        Assert.assertEquals("success", title);
    }

    @Test
    public void testLoginFail_InvalidPassword() {
        String title = performLogin("ahsan", "wrong_pass", "1990-01-01");
        System.out.println("Title (Invalid Password Test): " + title);
        Assert.assertEquals("fail", title);
    }

    @Test
    public void testLoginFail_InvalidDob() {
        String title = performLogin("ahsan", "ahsan_pass", "2000-01-01");
        System.out.println("Title (Invalid DOB Test): " + title);
        Assert.assertEquals("fail", title);
    }

    @Test
    public void testLoginFail_InvalidDobFormat() {
        String title = performLogin("ahsan", "ahsan_pass", "01-01-1990");
        System.out.println("Title (Invalid DOB Format Test): " + title);
        Assert.assertEquals("fail", title);
    }

    @Test
    public void testLoginFail_EmptyUsername() {
        String title = performLogin("", "ahsan_pass", "1990-01-01");
        System.out.println("Title (Empty Username Test): " + title);
        Assert.assertEquals("fail", title);
    }
}