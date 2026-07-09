 package naresh.com.scripts;

import org.testng.annotations.Test;

import naresh.com.common.Amazone_Common;
import naresh.com.main.Main_Class;

public class Amazone_Script_1 extends Main_Class{
  @Test
  public void Amazon_Script() {
	  Amazone_Common.Amazon_SendData();
  }
}
