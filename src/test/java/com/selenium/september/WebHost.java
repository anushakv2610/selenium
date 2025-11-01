package com.selenium.september;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebHost {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("C:\\Users\\My PC\\Downloads\\google.html");
		WebElement loginbtn = driver.findElement(By.tagName("a"));
		Thread.sleep(3000);
		loginbtn.click(); 
		Thread.sleep(3000);
		driver.close();
		//locator id
		/*WebElement emailField = driver.findElement(By.id("email"));
		Thread.sleep(3000);
		emailField.sendKeys("manu");
		driver.findElement(By.id("email")).sendKeys("manu");Thread.sleep(3000);
		driver.findElement(By.id("email")).clear();*/
		//locator-name
		/*WebElement username = driver.findElement(By.name("email"));
		username.sendKeys("priya");Thread.sleep(2000);username.clear();*/
		//locator - class name
		/*WebElement pwd = driver.findElement(By.className("input_error"));
		pwd.sendKeys("1234");
		Thread.sleep(3000);
		pwd.clear();*/
		
	}
		

}
