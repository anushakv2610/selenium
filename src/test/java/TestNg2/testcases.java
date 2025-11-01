package TestNg2;

import java.sql.Driver;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class testcases {
	@BeforeClass
	public void navigate() {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/v1/");
	}
	@Test
	@Parameters({"UN","PWD"})
	
	

	void test1(String username,String pssword) { 
		
		
	}

}
