package com.selenium.september;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class X_pathex {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.navigate().to("file:///C:/Users/My%20PC/Downloads/BesantTutorials.html");
		//Thread.sleep(2000);
		//driver.findElement(By.xpath("//label[text()='Male']")).click();
		driver.findElement(By.xpath("//label[.='Male']")).click();
	}

}
