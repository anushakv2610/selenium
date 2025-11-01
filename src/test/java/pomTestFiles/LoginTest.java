package pomTestFiles;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import pageFiles.LoginPage;

public class LoginTest {
	WebDriver driver;
	LoginPage loginP;
	@BeforeMethod
	void setup() {
		driver=new ChromeDriver();
		loginP=new LoginPage(driver);
		driver.manage().window().maximize();
		driver.get("https://www.saucedemo.com/");	
	}
	@Test
	void validLogin() {
		loginP.login("standard_user", "secret_sauce");
		String backpack =driver.findElement(By.xpath("//div[.='Sauce Labs Backpack']")).getText();
		Assert.assertEquals(backpack,"Sauce Labs Backpack");
	}
	@Test
	void invalidloginwitoutun() {
		loginP.enterPass("anu");
		loginP.loginBtnClick();
		Assert.assertEquals(loginP.getError(),"Epic sadface: Username is required");
	}
	/*@DataProvider(name="data")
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
	}*/
	@Test
	void test1() {
		loginP.login("locked_out_user","secret_sauce");
		loginP.loginBtnClick();
		Assert.assertEquals(loginP.getError(),"Epic sadface: Username is required");
	}
	@Test
	void test2() {
		loginP.login("problem_user","secret_sauce");
		loginP.loginBtnClick();
		Assert.assertEquals(loginP.getError(),"Epic sadface: Username is required");
	}
	@Test
	void test3() {
		loginP.login("performance_glitch_user","secret_sauce");
		loginP.loginBtnClick();
		Assert.assertEquals(loginP.getError(),"Epic sadface: Username is required");
	}
	
	@Test
	void test4() {
		loginP.login("error_user","secret_sauce");
		loginP.loginBtnClick();
		Assert.assertEquals(loginP.getError(),"Epic sadface: Username is required");
	}
	@Test
	void test5() {
		loginP.login("visual_user","secret_sauce");
		loginP.loginBtnClick();
		Assert.assertEquals(loginP.getError(),"Epic sadface: Username is required");
	}
	@Test
	void test6() {
		loginP.login("","secret_sauce");
		loginP.loginBtnClick();
		Assert.assertEquals(loginP.getError(),"Epic sadface: Username is required");
	}
	@Test
	void test7() {
		loginP.login("Standard_user","secret_sauce");
		loginP.loginBtnClick();
		Assert.assertEquals(loginP.getError(),"Epic sadface: Username is required");
	}
	@Test
	void test8() {
		loginP.login("1234","secret_sauce");
		loginP.loginBtnClick();
		Assert.assertEquals(loginP.getError(),"Epic sadface: Username is required");
	}
	@Test
	void test9() {
		loginP.login("standard_user","1234");
		loginP.loginBtnClick();
		Assert.assertEquals(loginP.getError(),"Epic sadface: Username is required");
	}
	@Test
	void test10() {
		loginP.login("123","123");
		loginP.loginBtnClick();
		Assert.assertEquals(loginP.getError(),"Epic sadface: Username is required");
	}
	@Test(dataProvider = "data")
	void loginTest(String user,String pass) {
		loginP.login(user, pass);
		String prdname = driver.findElement(By.xpath("//div[.='Sauce Labs Backpack']")).getText();
		Assert.assertEquals(prdname, "Sauce Labs Backpack");
	}
	@AfterMethod
	void tearDown() {
		driver.quit();
	}

}
