package naresh.com.scripts;

import java.io.IOException;

import org.testng.annotations.Test;

public class Writer_Provide_Ex extends Data_Writer_Ex{

	@Test
	public void Provide_Data() throws IOException  {
		Data_Writer_Ex.Writer("Sheet1", "Swain", 2, 1);
	}
}
