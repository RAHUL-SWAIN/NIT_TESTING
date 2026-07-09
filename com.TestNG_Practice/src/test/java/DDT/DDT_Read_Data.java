package DDT;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DDT_Read_Data {

	public static void main(String[] args) throws IOException {
		
		FileInputStream fl = new FileInputStream("C:\\Users\\hp\\Downloads\\Book1.xlsx");
		
		XSSFWorkbook wb = new XSSFWorkbook(fl);
		
		XSSFSheet shet = wb.getSheet("Sheet1");
		
		int count_row_num = shet.getLastRowNum();
			System.out.println("The Row Number = "+count_row_num);
		
		int count_cell_num = shet.getRow(0).getLastCellNum();
			System.out.println("The Cell Number = "+count_cell_num);
		
		
		

	}

}
