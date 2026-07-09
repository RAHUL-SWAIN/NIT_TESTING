package pra.com.common;

import org.openqa.selenium.By;
import org.testng.annotations.*;

import pra.com.scripts.Amazone_Scripts_1;

public class Amazone_Common extends Amazone_Scripts_1 {
	static By SearchBar = By.id("twotabsearchtextbox");
	static By SearchBtn = By.id("nav-search-submit-button");
	
	@Test
	public static void SendData() {
		driver.findElement(SearchBar).sendKeys("Tshirt");
		driver.findElement(SearchBtn).click();
	}
}
