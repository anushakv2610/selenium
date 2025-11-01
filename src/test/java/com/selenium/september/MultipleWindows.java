package com.selenium.september;

import java.util.Iterator;
import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class MultipleWindows {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver =new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/My%20PC/Downloads/BesantTutorials%20(1).html");
		driver.findElement(By.tagName("a")).click();
		Set<String> handles = driver.getWindowHandles();
		Iterator<String> it = handles.iterator();
		String parentWindow = it.next();
		String childWindow = it.next();
		driver.switchTo().window(childWindow);
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
		driver.close();
		driver.switchTo().window(parentWindow);
		Thread.sleep(2000);
		System.out.println(driver.getTitle());
		driver.quit();
		
	}

}
