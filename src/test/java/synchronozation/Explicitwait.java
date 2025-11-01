package synchronozation;

import java.nio.channels.AcceptPendingException;
import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedCondition;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class Explicitwait {
	public static void main(String[] args) {
		WebDriver driver= new ChromeDriver();
		driver.manage().window().maximize();
		driver.get("https://demoqa.com/alerts");
		JavascriptExecutor js=(JavascriptExecutor) driver;
		js.executeScript("window.scrollBy(0,210)");
		driver.findElement(By.id("timerAlertButton")).click();
		WebDriverWait ew = new WebDriverWait(driver,Duration.ofSeconds(6));
		ew.until(ExpectedConditions.alertIsPresent());
		driver.switchTo().alert().accept();
	}

}
