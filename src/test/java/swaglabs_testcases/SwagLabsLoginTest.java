package swaglabs_testcases;



import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.*;

public class SwagLabsLoginTest {

    WebDriver driver;

    

    @BeforeMethod
    public void launchBrowser() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        driver.get("https://www.saucedemo.com/");
    }

    @Parameters({"username", "password"})
    @Test
    public void loginTest(String username, String password) {
        driver.findElement(By.id("user-name")).sendKeys(username);
        driver.findElement(By.id("password")).sendKeys(password);
        driver.findElement(By.id("login-button")).click();

        // If valid login
        if (username.equals("standard_user") && password.equals("secret_sauce")) {
            String currentUrl = driver.getCurrentUrl();
            Assert.assertTrue(currentUrl.contains("inventory.html"), "✅ Login successful for valid user.");
        }
        // If locked out user
        else if (username.equals("locked_out_user") && password.equals("secret_sauce")) {
            String error = driver.findElement(By.cssSelector("[data-test='error']")).getText();
            Assert.assertTrue(error.contains("locked out"), "❌ Locked user should see locked message.");
        }
        // All other invalid combinations
        else {
            boolean errorShown = driver.findElement(By.cssSelector("[data-test='error']")).isDisplayed();
            Assert.assertTrue(errorShown, "❌ Error should display for invalid credentials.");
        }
    }

    @AfterMethod
    public void tearDown() {
        driver.quit();
    }
}



