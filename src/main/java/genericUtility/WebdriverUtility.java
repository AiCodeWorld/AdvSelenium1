package genericUtility;

import java.awt.Desktop.Action;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WebdriverUtility
{
   public void waitforpageToload(WebDriver driver)
   {
	   driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));   	   
   } 
   
   public void waitforvisibilityofElements(WebDriver driver, WebElement element)
   {
	   WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
	   wait.until(ExpectedConditions.visibilityOf(element));
   }
   // switching the frame
   
   public void switchToframe(WebDriver driver, int index )
   {
	   driver.switchTo().frame(index);
   }
   public void switchToframe(WebDriver driver, String idorname )
   {
	   driver.switchTo().frame(idorname);
   }
   
   public void switchToframe(WebDriver driver, WebElement framelement )
   {
	   driver.switchTo().frame(framelement);
   }
   
  // select the value from the dropdown
   
   public void select(WebElement element, int index)
   {
	   Select sel = new Select(element);
	   sel.selectByIndex(index);
   }
   public void select(WebElement element, String value)
   {
	   Select sel = new Select(element);
	   sel.selectByValue(value);
   }
   public void select1(WebElement element, String text)
   {
	   Select sel = new Select(element);
	   sel.deselectByVisibleText(text);
   }
  // mouse hover actions
   public void mouseHoverOnWebElement(WebDriver driver, WebElement element)
   {
	   Actions act = new Actions(driver);
	   act.moveToElement(element).perform();
   }
   public void clickOnOnWebElement(WebDriver driver, WebElement element)
   {
	   Actions act = new Actions(driver);
	   act.moveToElement(element).click().perform();
   }
   public void DoubleclickOnWebElement(WebDriver driver, WebElement element)
   {
	   Actions act = new Actions(driver);
	   act.moveToElement(element).perform();
   }
   public void RightclickOnWebElement(WebDriver driver, WebElement element)
   {
	   Actions act = new Actions(driver);
	   act.moveToElement(element).perform();
   }
 // alert actions
   public void switchToAlertAndAccept(WebDriver driver)
   {
	   driver.switchTo().alert().accept();
   }
   
   public void switchToAlertAndDismiss(WebDriver driver)
   {
	   driver.switchTo().alert().dismiss();
   }
   
   public void switchToAlertAndSendkeys(WebDriver driver,String text)
   {
	   driver.switchTo().alert().sendKeys(text);
   }
   
   public void switchToAlertAndgetText(WebDriver driver)
   {
	   driver.switchTo().alert().getText();
   }
}

