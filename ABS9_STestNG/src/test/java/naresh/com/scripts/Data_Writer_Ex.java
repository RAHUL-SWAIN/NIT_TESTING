package naresh.com.scripts;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Data_Writer_Ex {
	
	public static void Writer(String sheetname, String Cellvalue, int row, int cell) throws IOException {
	
  //Excel Location
	 String excel_path = "C:\\Users\\hp\\Downloads\\Book1.xlsx";
  
  //Create the Obj of File
	 File fl = new File(excel_path);
	 
  // Create the FileInputStream Object
	 FileInputStream fi = new FileInputStream(fl);	
	 
  // Create the Workbook Object
	 XSSFWorkbook wb = new XSSFWorkbook(fi);
	 
  // Locate the Sheet
	 XSSFSheet sheet = wb.getSheet(sheetname);
	 	sheet.getRow(row).createCell(cell).setCellValue(Cellvalue);
	 
  // Create the FileOutputStream Object
	  FileOutputStream fo =new FileOutputStream(new File(excel_path));
	  
	  wb.close();
	  fi.close();
	  fo.close(); 
	}
}
