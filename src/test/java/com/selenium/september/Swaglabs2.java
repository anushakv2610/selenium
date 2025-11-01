package com.selenium.september;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Swaglabs2 {
	static WebDriver driver;
	static void launch() {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/v1/");
	}
	static void testValidLogin() {
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
	}
	static void testINValidLogin() {
		driver.findElement(By.id("user-name")).sendKeys("invalid");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
	}
	static void tearDown() {
		driver.quit();
	}
	public static void main(String[] args) {
		launch();
		testValidLogin();
		tearDown();
		
		launch();
		testINValidLogin();
		tearDown();
	}
	
}
