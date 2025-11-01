package com.selenium.september;

import java.sql.Driver;

import org.openqa.selenium.By;
import org.openqa.selenium.By.ByCssSelector;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class LocatorSession {
	public static void main(String[] args) throws InterruptedException {
	WebDriver driver =new ChromeDriver();
	driver.manage().window().maximize();
	//was to playa video in youtube
	/*driver.get("https://www.youtube.com/");
	WebElement searchField = driver.findElement(By.name("search_query"));
	searchField.sendKeys("Upendra movie");
	searchField.submit();
	Thread.sleep(3000);
	driver.findElement(By.cssSelector("a[title='Upendra | Kannada Full HD Movie | Real Star Upendra | Raveena Tandon | Prema | Dhamini']")).click();*/
	//was to perform click action using linktext
	//driver.get("file:///C:/Users/My%20PC/Downloads/BesantTutorials.html");
	/*driver.findElement(By.linkText("Forgot Password?")).click();*/
	//was to perform click action using partial linktext
	/*driver.findElement(By.partialLinkText("Forgot")).click();*/
	//was to selectradio button using css selectors
	/*WebElement radiobtn = driver.findElement(By.cssSelector("label[for='female']"));
	radiobtn.click();*/
	//wasto perform click action using id in css selector
	/*WebElement link = driver.findElement(By.cssSelector("#a1"));
	link.click();*/
	//was to peform click actionby locating the elements using css selector for class name
	/*System.out.println(radiobtn.getText());*/
	//was to login facebook
	driver.get("https://www.facebook.com");
	driver.findElement(By.partialLinkText("Log")).click();
	/*driver.get("https://www.saucedemo.com/v1/");
	driver.findElement(By.cssSelector("#login-button")).click();*/
	
	
	
}

}
