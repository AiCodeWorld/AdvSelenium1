package campaign;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

// Test suite for batch execution of programs...
public class program1
	{
	 @Test
	  public void sample1()
	  {
		  WebDriver driver = new ChromeDriver();
		  driver.get("https://www.facebook.com/");
	}
}