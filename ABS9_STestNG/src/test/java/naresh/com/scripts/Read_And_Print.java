package naresh.com.scripts;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFRow;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Read_And_Print {

	public static void main(String[] args) throws IOException {
		//Locate the File
				FileInputStream fl =new FileInputStream("C:\\Users\\hp\\Downloads\\Book1.xlsx");
				
			//Workbook
				XSSFWorkbook wb = new XSSFWorkbook(fl);
				
			//Locate the Sheet - Your data available in Which no of sheet 
				XSSFSheet sheet = wb.getSheet("Sheet1");
				
			//Count the Row
				int count_row = sheet.getLastRowNum();
					System.out.println("The no of row's is =" + count_row);
			
		    //Count the Column
				int cell = sheet.getRow(0).getLastCellNum();
					System.out.println("The no of cell is = "+ cell);
					
			//Print the data
				for(int i=0;i<count_row;i++) {
					XSSFRow count = sheet.getRow(i);
				  for(int j=0;j<cell;j++) {
					  String data = count.getCell(j).toString();
					   System.out.print(" | "+data);
				  }
				  System.out.println("");
				}
			}

	

}
