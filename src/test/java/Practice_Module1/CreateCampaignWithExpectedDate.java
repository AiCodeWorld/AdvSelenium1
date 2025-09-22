package Practice_Module1;

import java.text.SimpleDateFormat;
import java.time.Duration;
import java.util.Calendar;
import java.util.Date;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;


public class CreateCampaignWithExpectedDate 
{
   public static void main(String[] args) 
   {
	  System.setProperty("webdriver.edge.driver", "C:\\Program Files (x86)\\Microsoft\\Edge\\Application\\msedgedriver.exe");
	  WebDriver driver = new EdgeDriver();
	  driver.manage().window().maximize();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.get("http://49.249.28.218:8098/");
	  driver.findElement(By.id("username")).sendKeys("rmgyantra");
	  driver.findElement(By.id("inputPassword")).sendKeys("rmgy@9999");
	  driver.findElement(By.xpath("//button[text()='Sign In']")).click();
	  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
	  driver.findElement(By.xpath("//span[text()='Create Campaign']")).click();
	  driver.findElement(By.name("campaignName")).sendKeys("NinzaTYP");
	  WebElement Target_size = driver.findElement(By.name("targetSize"));
	  Target_size.clear();
	  Target_size.sendKeys("2");
	  Date d = new Date();
	  SimpleDateFormat sim = new SimpleDateFormat("dd-MM-yyyy");
	  String formatdate = sim.format(d);
	  Calendar calender = sim.getCalendar();
	  calender.add(Calendar.DAY_OF_MONTH, 30);
	  String required = sim.format(calender.getTime());
	  driver.findElement(By.name("expectedCloseDate")).sendKeys(required);
	  driver.findElement(By.xpath("//button[text()='Create Campaign']")).click();
	  WebElement toastmsg = driver.findElement(By.xpath("//div[@role='alert']"));
	  WebDriverWait wait = new WebDriverWait(driver,Duration.ofSeconds(10));
	  wait.until(ExpectedConditions.visibilityOf(toastmsg));
	  String msg = toastmsg.getText();
		if(msg.contains("NinzaTYP"))
		{
			System.out.println("Camapign created");
		}
		else
		{
			System.out.println("Campaign not created");
		}
		WebElement userIcon = driver.findElement(By.className("user-icon"));
		Actions action = new Actions(driver);
		action.moveToElement(userIcon).perform();
		WebElement logoutBtn = driver.findElement(By.xpath("//div[text()='Logout ']"));
		action.moveToElement(logoutBtn).click().perform();

		// Close Browser
		driver.quit();

	  
	  
   }
}
