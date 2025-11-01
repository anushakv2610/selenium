package com.selenium.september;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames2 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/My%20PC/Downloads/Frames.html");
		List<WebElement> frames = driver.findElements(By.tagName("iframe"));
		System.out.println(frames.size());
		driver.switchTo().frame(0);
		//driver.switchTo().frame("frame1");
		driver.findElement(By.tagName("button")).click();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		driver.switchTo().frame(0);
		Thread.sleep(2000);
		driver.findElement(By.tagName("button")).click();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		driver.quit();
		
		
	}

}
