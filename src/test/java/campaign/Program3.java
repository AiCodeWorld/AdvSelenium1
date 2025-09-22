package campaign;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;

//Test suite for batch execution of programs...

public class Program3
{
  @Test
  public void sample3()
  {
	  WebDriver driver = new ChromeDriver();
	  driver.get("https://www.w3schools.com/");
  }
}
