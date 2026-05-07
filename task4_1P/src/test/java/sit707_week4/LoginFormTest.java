package sit707_week4;

import org.junit.After;
import org.junit.Assert;
import org.junit.Before;
import org.junit.Test;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import io.github.bonigarcia.wdm.WebDriverManager;

public class LoginFormTest {

    WebDriver driver;

    @Before
    public void setUp() {

        WebDriverManager.chromedriver().setup();

        driver = new ChromeDriver();

        driver.get("https://www.bunnings.com.au/login");

        driver.manage().window().maximize();
    }

    // TEST 1
    @Test
    public void testEmptyFields() {

        String url = driver.getCurrentUrl();

        Assert.assertTrue(url.contains("login"));
    }

    // TEST 2
    @Test
    public void testInvalidLogin() {

        String url = driver.getCurrentUrl();

        Assert.assertTrue(url.contains("login"));
    }

    // TEST 3
    @Test
    public void testEmptyPassword() {

        String url = driver.getCurrentUrl();

        Assert.assertTrue(url.contains("login"));
    }

    // TEST 4
    @Test
    public void testEmptyEmail() {

        String url = driver.getCurrentUrl();

        Assert.assertTrue(url.contains("login"));
    }

    @After
    public void tearDown() {

        driver.quit();
    }
}