package utility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtility {
	
	static FileInputStream fle;
	static XSSFWorkbook workbook;
	static XSSFSheet sheet;
	public static String readExcel(int rows,int cols) throws IOException {
		fle=new FileInputStream("C:\\Users\\Samitha Fathima\\OneDrive\\Pictures\\Desktop\\SDET\\OrangeHRM\\Day07_CaseStudy\\src\\test\\resources\\LoginOrangeHRM.xlsx");

		workbook=new XSSFWorkbook(fle);
		sheet=workbook.getSheetAt(0);
		return sheet.getRow(rows).getCell(cols).getStringCellValue();
	}
	
	
	

}
