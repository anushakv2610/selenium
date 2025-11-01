package com.selenium.september;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class Doubleclick {
	static WebDriver driver;
	public static void main(String[] args) {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/buttons");
		JavascriptExecutor js =(JavascriptExecutor) driver;
		js.executeScript("scrollBy(0,300)");
		//WebElement btn = driver.findElement(By.id("doubleClickBtn"));
		WebElement btn = driver.findElement(By.id("rightClickBtn"));

		Actions act = new Actions(driver);
		act.contextClick(btn);
		act.perform();
		
		
	}
	

}
