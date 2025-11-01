package synchronozation;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.openqa.selenium.interactions.Actions;

public class KeywordDrivenTest {
	static WebDriver driver;
	static void fetchKey() throws IOException {
		FileInputStream file = new FileInputStream("C:/Users/My PC/Downloads/KeywordDrivenTest.xlsx");
		XSSFWorkbook book= new XSSFWorkbook(file);
		XSSFSheet sheet = book.getSheetAt(0);
		int totalRows=sheet.getPhysicalNumberOfRows();
		for(int i=1;i<totalRows;i++) {
			String keyword=sheet.getRow(i).getCell(0).toString();
			String param1=sheet.getRow(i).getCell(1).toString();
			String param2=sheet.getRow(i).getCell(2).toString();
			actions(keyword,param1,param2);
			
		}
	}
	private static void actions(String keyword, String param1, String param2) {
		// TODO Auto-generated method stub
		switch(keyword) {
		case "OpenBrowser":
			if (param1.equalsIgnoreCase("chrome")) {
				driver = new ChromeDriver();
				
			}
			else {
				driver=new FirefoxDriver();
			}
			break;
		case "NavigateToUrl" :driver.get(param1);
		break;
		case "EnterUName": driver.findElement(By.xpath(param1)).sendKeys(param2);;
		break;
		case "EnterPwd": driver.findElement(By.xpath(param1)).sendKeys(param2);;
		break;
		default:
			break;
		}
	}
	public static void main(String[] args) throws IOException {
		fetchKey();
	}

}
