package Practice_Module1;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.edge.EdgeDriver;

public class EdgeDriverPathSetAndTest 
{
   public static void main(String[] args) throws InterruptedException 
   {    //set path to edge driver
	   System.setProperty("webdriver.edge.driver", "C:\\Program Files (x86)\\Microsoft\\Edge\\Application\\msedgedriver.exe");
	   
	   //create instance
	   WebDriver driver = new EdgeDriver();
	   //navigate to browser
	   driver.get("https://www.google.com/");
	   
	   driver.manage().window().maximize();
	   Thread.sleep(2000);
   }
}
