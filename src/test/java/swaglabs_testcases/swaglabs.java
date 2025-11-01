package swaglabs_testcases;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class swaglabs {
	WebDriver driver;

	@Test
	@Parameters({ "UN", "PWD" })
	void loginTest(String user, String pass) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com");
	}

	@Test
	void test1() {
		driver.findElement(By.id("user-name")).sendKeys("UN");
		driver.findElement(By.id("password")).sendKeys("PWD");
		driver.findElement(By.id("login-button")).click();

	}
	@AfterMethod
	void teardown() {
		driver.quit();
	}
}
	