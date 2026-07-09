package pra.com.scripts;

import org.testng.annotations.Test;

import pra.com.common.Amazone_Common;
import pra.com.main.MainClass;

public class Amazone_Scripts_1 extends MainClass {
	
	@Test
	public void Amazone_Script_Run() {
		Amazone_Common.SendData();
	}
}
