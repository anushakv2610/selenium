package TestNg2;

import static org.testng.Assert.assertEquals;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class datadriventestng {
	WebDriver driver;
	@DataProvider(name="data")
	Object[][] fetchData() throws IOException{
		FileInputStream file = new FileInputStream("C:/Users/My PC/Documents/Book1.xlsx");
		XSSFWorkbook book= new XSSFWorkbook(file);
		XSSFSheet sheet = book.getSheetAt(0);
		int rows= sheet.getLastRowNum();
		short cell = sheet.getRow(0).getLastCellNum();
		Object[][] arr= new Object[rows][cell];
		for(int i=1;i<=rows;i++) {
			for(int j=0;j<cell;j++) {
				arr[i-1][j]=sheet.getRow(i).getCell(j).toString();
			}
		
		}
		return arr;
	}
	@Test(dataProvider = "data")
	void loginTest(String user,String pass) {
		driver=new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com");
		driver.findElement(By.id("user-name")).sendKeys(user);
		driver.findElement(By.id("password")).sendKeys(pass);
		driver.findElement(By.id("login-button")).click();
		String prdname = driver.findElement(By.xpath("//div[.='Sauce Labs Backpack']")).getText();
		Assert.assertEquals(prdname, "Sauce Labs Backpack");
	}
	@AfterMethod
	void teardown() {
		driver.quit();
	}
	

}
