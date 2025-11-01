package com.selenium.september;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class LaunchBrowser {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		//WebDriver driver =new FirefoxDriver();
		driver.manage().window().maximize();
		Thread.sleep(2000);
		//driver.close();
		driver.quit();
	}

}
