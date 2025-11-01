package com.selenium.september;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.Select;

public class DropDown {
	static WebDriver driver;
	public static void main(String[] args) throws InterruptedException {
		driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("file:///C:/Users/My%20PC/Downloads/DropDown.html");
		 WebElement dropdown = driver.findElement(By.className("dropdown"));
		 Select s = new Select(dropdown);
		  List<WebElement> options = s.getOptions();
		  //to get options
		 /* for (WebElement values : options) {
			  System.out.println(values.getText());
			
		}
		  driver.quit();*/
		 // s.selectByIndex(2);
		  s.selectByVisibleText("Upendra");
		  s.selectByValue("sathya");
		  Thread.sleep(3000);
		  s.deselectByIndex(3);
		 
	}

}
