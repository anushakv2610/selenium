package TestNg2;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class DataDrivenTest {
	public static void main(String[] args) throws IOException {
		FileInputStream file = new FileInputStream("C:/Users/My PC/Documents/Book1.xlsx");
		XSSFWorkbook book= new XSSFWorkbook(file);
		XSSFSheet sheet = book.getSheetAt(0);
		int rows= sheet.getLastRowNum();
		short cell = sheet.getRow(0).getLastCellNum();
		for(int i=0;i<=rows;i++) {
			for(int j=0;j<cell;j++) {
				System.out.print(sheet.getRow(i).getCell(j).toString()+" ");
			}
			System.out.println();
		}
	}
	

}
