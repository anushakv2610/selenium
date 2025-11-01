package com.selenium.september;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class DynamicXpaths {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		/*driver.get("https://www.saucedemo.com/v1/");
		
		WebElement username = driver.findElement(By.xpath("//input[@class='form_input' and @placeholder='Username']"));
		//WebElement username = driver.findElement(By.xpath("//input[@id='user-name' or @placeholder='Username']"));
		username.sendKeys("anu");*/
		driver.get("https://www.facebook.com");
		Thread.sleep(2000);
		/*WebElement username = driver.findElement(By.xpath("//input[contains(@placeholder,'Email address')]"));
		username.sendKeys("anu");
		driver.findElement(By.xpath("//button[contains(text(),'Log')]")).click();*/
		//WebElement username = driver.findElement(By.xpath("//*[@name='email']"));
		WebElement username = driver.findElement(By.xpath("//*[@name='email']"));
		username.sendKeys("anu");
		WebElement password = driver.findElement(By.xpath("//input[starts-with(@placeholder,'Pass')]"));
		password.sendKeys("123");
	}

}
