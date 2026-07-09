package DDT;

import java.io.File;
import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class Write_Data {
	public void data_write(String Sheetname, String Cellvalue, int row, int cell) throws IOException {
		
		String  excel_path = "C:\\Users\\hp\\Downloads\\Book1.xlsx";
		
		File fil = new File(excel_path);
		
		FileInputStream fl = new FileInputStream(fil);
		
		XSSFWorkbook wb = new XSSFWorkbook(fl);
		
		XSSFSheet sheets = wb.getSheet("Sheet2");
			sheets.getRow(row).createCell(cell).setCellValue(Cellvalue);
			
			FileOutputStream fo = new FileOutputStream(new File(excel_path));
				wb.write(fo);
				fo.close();
				fl.close();
	}

	public static void main(String[] args) throws IOException {
		Write_Data obj = new Write_Data();
		
		obj.data_write("Sheet2", "Kendrapara, Rajnagar", 2, 2);
	}

}
