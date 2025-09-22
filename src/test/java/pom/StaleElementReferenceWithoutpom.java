package pom;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleElementReferenceWithoutpom {

	public static void main(String[] args)
	{
	   WebDriver driver = new ChromeDriver();
	   driver.get("https://www.instagram.com");
	   driver.manage().window().maximize();
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	   WebElement UN = driver.findElement(By.name("username"));
	   WebElement PWD = driver.findElement(By.name("password"));
	   UN.sendKeys("aniket");
	   PWD.sendKeys("123456");
	   driver.navigate().refresh();
	   UN.sendKeys("aniket");
	   PWD.sendKeys("123456");
	}

}
