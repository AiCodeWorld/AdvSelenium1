package org.TestNG;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

public class FlipkartDpWithExcel {
	public Object[][] logindetails() throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream("C:\\Users\\Aniket\\Desktop\\DpE30.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sh = wb.getSheet("Sheet2");
		int rowcount = sh.getLastRowNum();
		Object[][] objarr = new Object[rowcount][2];
		for (int i = 0; i < rowcount; i++) {
			objarr[i][0] = sh.getRow(i + 1).getCell(0).getStringCellValue();
			objarr[i][1] = sh.getRow(i + 1).getCell(1).getStringCellValue();
		}
		return objarr;
	}

	public void login(String brandname, String product) throws InterruptedException {
		WebDriver driver = new ChromeDriver();
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		driver.get("https://www.flipkart.com");
		driver.findElement(By.xpath("//input[text()='Apple iPhone 13 (Starlight, 128 GB)']")).sendKeys(brandname);
		driver.findElement(By.xpath("//input[text()='Apple iPhone 16 (Black, 128 GB)']")).sendKeys(product);
		Thread.sleep(2000);
		driver.quit();

	}
}
