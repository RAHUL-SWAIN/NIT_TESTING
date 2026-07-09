package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFCell;
import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Pint_Data {

	public static void main(String[] args) throws IOException {
		
		FileInputStream fl = new FileInputStream("C:\\Users\\hp\\Downloads\\Book1.xlsx");
		
		XSSFWorkbook wb = new XSSFWorkbook(fl);
		
		XSSFSheet shet = wb.getSheet("Sheet1");
		
		int count_row = shet.getLastRowNum();
			System.out.println(count_row);
			
		int count_cell = shet.getRow(0).getLastCellNum();
			System.out.println(count_cell);
			
 //Print the Data
		for(int i=0;i<count_row;i++) {
			for(int j=0;j<count_cell;j++) {
				String data = shet.getRow(i).getCell(j).toString();
					System.out.print(" | " +data);
			}
			System.out.println();
		}
		

	}

}
