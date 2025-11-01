package com.selenium.september;

import java.awt.AWTException;
import java.awt.Robot;
import java.awt.event.KeyEvent;

import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.interactions.Actions;

public class Axes {
	public static void main(String[] args) throws AWTException, InterruptedException {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.youtube.com/");
		WebElement shorts = driver.findElement(By.xpath("//a[@title='Shorts' or .//yt-formatted-string[text()='Shorts']]"));
		shorts.click();
		//Robot r= new Robot();
		
		
		//r.mouseWheel(2000);
		//Thread.sleep(2000);
		//r.mouseWheel(-2000);
		//r.keyPress(KeyEvent.VK_ENTER);
		//Thread.sleep(2000);
		//r.keyRelease(KeyEvent.VK_ENTER);
		Actions actions = new Actions(driver);

		// Scroll through 5 shorts (one by one)
		for (int i = 0; i < 5; i++) {
		    actions.sendKeys(Keys.ARROW_DOWN).perform();  // scroll to next Shorts
		    Thread.sleep(3000);  // wait for video to play a bit
		}
		
		
		
	}

}
