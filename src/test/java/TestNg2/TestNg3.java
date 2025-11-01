package TestNg2;

import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

public class TestNg3 {
	@Test(groups="smoke")
	@Parameters(("browse"))
	void test1(String browser) {
		if(browser.equals("chrome")) {
			new ChromeDriver();
		}
		else if (browser.equals("edge")) {
			new EdgeDriver();
			
		}
		System.out.println("smoke testing");
	}
	@Test(groups="smoke")
	void test2() {
		System.out.println("smoke testing2");
	}
	@Test(groups="smoke")
	void test3() {
		System.out.println("smoke testing3");
	}
	@Test(groups="Regression", dependsOnMethods = "login")
	void test4() {
		System.out.println("Regression testing");
	}
	@Test(groups="Regression")
	void test5() {
		System.out.println("Regression testing2");
	}
	@Test
	void login() {
		System.out.println("login before test");
	}
	

}
