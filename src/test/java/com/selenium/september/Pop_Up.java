package com.selenium.september;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class Pop_Up {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver=new ChromeDriver();
		driver.manage().window().maximize();
		//driver.get("https://practice-automation.com/popups/");
		//simple alert pop up
		/*driver.findElement(By.xpath("//b[.='Alert Popup']")).click();
		Thread.sleep(2000);
		driver.switchTo().alert().accept();*/
		// confirm popup
		/*driver.findElement(By.xpath("//b[.='Confirm Popup']")).click();
		Thread.sleep(2000);
		//driver.switchTo().alert().accept();
		driver.switchTo().alert().dismiss();*/
		//prompt pop up
		/*driver.findElement(By.xpath("//b[.='Prompt Popup']")).click();
		Thread.sleep(2000);
		//driver.switchTo().alert().accept();
		driver.switchTo().alert().sendKeys("anu");
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		//driver.switchTo().alert().dismiss();*/
		
		
		
		//-------------------------------------------------------
		driver.get("https://practice-automation.com/file-upload/");
		driver.findElement(By.xpath("//input[@type='file']")).sendKeys("C:/Users/My PC/Downloads/resume anu.pdf");
		Thread.sleep(2000);
		driver.findElement(By.id("upload-btn")).click();
	}

}
