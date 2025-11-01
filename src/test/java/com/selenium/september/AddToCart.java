package com.selenium.september;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;

public class AddToCart {
	public static void main(String[] args) throws InterruptedException {
		ChromeOptions options = new ChromeOptions();
		options.addArguments("--guest");
		WebDriver driver = new ChromeDriver(options);
		
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com");
		/*List<WebElement> inputfields = driver.findElements(By.xpath("//input[@class='input_error form_input']"));
		System.out.println(inputfields.size());
		Thread.sleep(4000);
		WebElement username = inputfields.get(0);
		WebElement password = inputfields.get(1);
		username.sendKeys("standard_user");
		password.sendKeys("secret_sauce");*/
		driver.findElement(By.id("user-name")).sendKeys("standard_user");
		driver.findElement(By.id("password")).sendKeys("secret_sauce");
		driver.findElement(By.id("login-button")).click();
		WebElement addtocart = driver.findElement(By.className("inventory_item_name"));
		addtocart.click();
		Thread.sleep(2000);
		driver.findElement(By.xpath("//button[text()='Add to cart']")).click();
		Thread.sleep(2000);
		WebElement add = driver.findElement(By.className("shopping_cart_link"));
		add.click();
		/*Thread.sleep(2000);
		driver.findElement(By.id("continue-shopping")).click();*/
		Thread.sleep(2000);
		WebElement check = driver.findElement(By.xpath("//button[text()='Checkout']"));
		check.click();
		
		
	}

}
