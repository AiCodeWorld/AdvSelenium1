package org.TestNG;

import org.testng.Reporter;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;
import org.testng.annotations.Test;

public class Configuration
{  @Test
   public void test1()
   {
	   Reporter.log("testscript done1", true);
   }
   @Test
   public void test2()
   {
	   Reporter.log("testscript done2", true);
   }
   @Test
   public void test3()
   {
	   Reporter.log("testscript done3", true);
   }
   @BeforeSuite
   public void beforeSuit()
   {
	   Reporter.log("db connection",true);
   }
   @AfterSuite
   public void aftersuit()
   {
	   Reporter.log("close db connection",true);
   }
   @BeforeTest
   public void beforetest()
   {
	   Reporter.log("parellel execution");
   }
   @AfterTest
   public void aftertest()
   {
	   Reporter.log("parellel execution");
   }
   @BeforeClass
   public void beforeclass()
   {
	   Reporter.log("launching browser",true);
   }
   @AfterClass
   public void afterclass()
   {
	   Reporter.log("closing browser",true);
   }
   @BeforeMethod
   public void beforemethod()
   {
	   Reporter.log("login to app",true);
   }
   @AfterMethod
   public void aftermethod()
   {
	   Reporter.log("logout from app",true);
   }
   
}
