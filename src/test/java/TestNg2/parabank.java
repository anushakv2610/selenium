package TestNg2;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class parabank {
		WebDriver driver;
		@DataProvider(name="data")
		Object[][] fetchData() throws IOException {
			FileInputStream file = new FileInputStream("C:/Users/My PC/Documents/Book11.xlsx");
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
		void loginTest(String fname,String lname,String address,String city,String state,String zip,String no,String ssn,String un,String pwd,String repat) {
			driver=new ChromeDriver();
			driver.manage().window().maximize();
	
			driver.get("https://parabank.parasoft.com/parabank/register.htm");
			driver.findElement(By.id("customer.firstName")).sendKeys(fname);
			driver.findElement(By.id("customer.lastName")).sendKeys(lname);
			driver.findElement(By.id("customer.address.street")).sendKeys(address);
			driver.findElement(By.id("customer.address.city")).sendKeys(city);
			driver.findElement(By.id("customer.address.state")).sendKeys(state);
			driver.findElement(By.id("customer.address.zipCode")).sendKeys(zip);
			driver.findElement(By.id("customer.phoneNumber")).sendKeys(no);
			driver.findElement(By.id("customer.ssn")).sendKeys(ssn);
			driver.findElement(By.id("customer.username")).sendKeys(un);
			driver.findElement(By.id("customer.password")).sendKeys(pwd);
			driver.findElement(By.id("repeatedPassword")).sendKeys(repat);
			driver.findElement(By.className("button")).click();
		}	
		@AfterMethod
		void teardown() {
			driver.quit();
		}
		

	}



