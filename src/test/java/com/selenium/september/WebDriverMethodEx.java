package com.selenium.september;

import org.jspecify.annotations.Nullable;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class WebDriverMethodEx {
	public static void main(String[] args) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.facebook.com");
		driver.manage().window().maximize();
		//Thread.sleep(2000);
		// verifying title
		 String title =driver.getTitle();
		 System.out.println(title);
		 if(title.equals("Facebook – log in or sign up")) {
			 System.out.println("TC pass");
		 }
		 else {
			 System.out.println("TC fail");
		 }
		 driver.quit();
		//get url
		
		/*String url = driver.getCurrentUrl();
		System.out.println(url);*/
		//minimize
		/*driver.manage().window().minimize();
		driver.close();*/
		//pagesource
	
		/*String src = driver.getPageSource();
		System.out.println(src);*/
		
		
	}

}
