package pom;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class StaleElementReferenceWithpom
{
   public static void main(String[] args)
   {
	  WebDriver driver = new ChromeDriver();
	  driver.get("https://www.instagram.com");
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  Instaloginpage lp = new Instaloginpage(driver);
	  lp.getUN().sendKeys("Aniket111");
	  lp.getPWD().sendKeys("1234556");
	  driver.navigate().refresh();
	  lp.getUN().sendKeys("Aniket111");
	  lp.getPWD().sendKeys("1234556");
	  
   }
}
