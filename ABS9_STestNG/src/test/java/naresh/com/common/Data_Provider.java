package naresh.com.common;

import java.util.concurrent.TimeUnit;

import org.openqa.selenium.By;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import naresh.com.main.Main_Class;

public class Data_Provider extends Main_Class {
   // Locaters
	static By uname = By.id("username");
	static By psw  = By.id("password");
    static By login = By.id("Login");
	
  @Test(dataProvider="logindata")
  public void Senddata(String username, String password) {
	  driver.findElement(uname).sendKeys(username);
	  driver.findElement(psw).sendKeys(password);
	  driver.manage().timeouts().implicitlyWait(30, TimeUnit.SECONDS);
	  driver.findElement(login).click();
  }
	
  @DataProvider(name="logindata")
  public Object[][] logindata() {
	  
	  Object[][] data = new Object[2][2];
	  
	  data[0][0] = "abcdef@gmail.com";
	  data[0][1] = "sfgssfg";
	  data[1][0] = "gfdsaw@gmail.com";
	  data[1][1] = "mllmlmlml";
	  return data;
  }
}
