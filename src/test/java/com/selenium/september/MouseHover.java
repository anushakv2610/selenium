package com.selenium.september;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.interactions.Actions;

public class MouseHover {
	static WebDriver driver;
	public static void main(String[] args) throws AWTException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/tool-tips");
		JavascriptExecutor js= (JavascriptExecutor)driver;
		js.executeScript("scrollBy(0,300)");
		/*Robot r =new Robot();
		r.keyPress(KeyEvent.VK_PAGE_DOWN);
		r.keyRelease(KeyEvent.VK_PAGE_DOWN);*/
		
		WebElement button = driver.findElement(By.id("toolTipButton"));
		Actions act =new Actions(driver);
		act.moveToElement(button);
		act.perform();
		
	}

}
