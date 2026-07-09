package naresh.com.common;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import naresh.com.scripts.Amazone_Script_1;

public class Amazone_Common extends Amazone_Script_1 {
	static By Searchbar = By.id("twotabsearchtextbox");
	static By Searchicon = By.id("nav-search-submit-button");
  @Test
  public static void Amazon_SendData() {
	  driver.findElement(Searchbar).sendKeys("java");
	  driver.findElement(Searchicon).click();
  }
}
