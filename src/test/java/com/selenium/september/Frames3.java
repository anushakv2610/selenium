package com.selenium.september;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames3 {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/My%20PC/Downloads/Frames.html");
		WebElement frame1 = driver.findElement(By.xpath("//iframe[@id='frame1']"));
		driver.switchTo().frame(frame1);
		System.out.println(driver.findElement(By.tagName("h2")).getText());
		driver.switchTo().frame(0);
		System.out.println(driver.findElement(By.tagName("h3")).getText());
		driver.switchTo().parentFrame();
		driver.findElement(By.tagName("button"));
		driver.quit();
		
	}

}
