package com.selenium.september;
/*was to perform multiple login in swag labs using different username*/

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Locator_session {
static WebDriver driver;
static void launch() {
	driver = new ChromeDriver();
	driver.manage().window().maximize();
	driver.navigate().to("https://www.saucedemo.com/v1/");
}
public static void main(String[] args) throws InterruptedException {
	launch();
	
	Thread.sleep(2000);
	String userlist = driver.findElement(By.id("login_credentials")).getText();
	System.out.println(userlist);
	String[] username = userlist.split("\n");
	driver.quit();
	for(int i=1;i<username.length;i++) {
		System.out.println(username[i]);
		launch();
		driver.findElement(By.id("user-name")).sendKeys(username[i]);
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		driver.quit();
	}
}



}
