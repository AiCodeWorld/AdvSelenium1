package campaign;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.annotations.Test;
//Test suite for batch execution of programs...
public class Program2 
{
	@Test
	public void sample2() 
	{
		WebDriver driver = new ChromeDriver();
		driver.get("https://www.instagram.com/");
	}
}
