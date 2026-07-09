package pra.com.scripts;

import org.testng.annotations.Test;

import pra.com.common.Login_salesforce;
import pra.com.main.MainClass;

public class Salesforce_login extends MainClass{
  @Test
  public static void Salesforce_Scripts() {
	  Login_salesforce.Login();
  }
}
