package org.TestNG;

import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class DataProviderDemo
// We can run multiple test cases with different set of data
{  
   @DataProvider
   public Object[][] logindetails()
   {
	   Object obj[][] = new Object[3][2];
	   obj[0][0] = "Aniket";
	   obj[0][1] = "Aniket123";
	   
	   obj[1][0] = "Rahul";
	   obj[1][1] = "Rahul123";
	   
	   obj[2][0] = "Raju";
	   obj[2][1] = "Raju123";
	   
	   return obj;	   
   }
   @Test(dataProvider = "logindetails")
   public void login(String username, String Password)
   {
	   System.out.println(username +"======>"+ Password);
   }
}
