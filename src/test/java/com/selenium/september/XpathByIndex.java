package com.selenium.september;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class XpathByIndex {
	public static void main(String[] args) {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		//xpath by index
		//driver.get("https://www.saucedemo.com/");
		//WebElement password = driver.findElement(By.xpath("(//input[@class=\"form_input\"])[2]"));
		//password.sendKeys("anu");
		//String title = driver.findElement(By.xpath("//div[@class='login_wrapper']/../div[1]")).getText();
		//System.out.println(title);
		driver.get("file:///C:/Users/My%20PC/Downloads/dynamic.html");
		/*String startson = driver.findElement(By.xpath("(//div[@class='card'])[1]//div[3]")).getText();
		System.out.println(startson);*/
		//sibling fuction
		//String name = driver.findElement(By.xpath("//div[.='Data Science']/preceding-sibling::div")).getText();
		String name = driver.findElement(By.xpath("//div[.='Data Science']/following-sibling::div")).getText();	
		System.out.println(name);
	}

}
