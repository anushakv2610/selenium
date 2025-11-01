package com.selenium.september;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class Frames {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/frames");
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("scrollBy(0,400)");
		
		
		driver.switchTo().frame("frame1");
		Thread.sleep(2000);
		WebElement title = driver.findElement(By.id("sampleHeading"));
		System.out.println(title.getText());
		driver.switchTo().defaultContent();
		WebElement mainpage = driver.findElement(By.xpath("//h1[@class='text-center']"));
		System.out.println(mainpage.getText());
	}

}
