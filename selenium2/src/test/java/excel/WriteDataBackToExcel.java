package excel;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class WriteDataBackToExcel {

	
	public static void main(String[] args) throws IOException {
		FileInputStream fis=new FileInputStream("C:\\Users\\Acer\\Desktop\\data\\register.xlsx");
		
		//step2:Open workbook in read mode
		Workbook wb = WorkbookFactory.create(fis);
		
		//step3:get the control of the sheet
		Sheet sh = wb.getSheet("org");
		Row row = sh.getRow(1);
		Cell cel = row.createCell(4);
		cel.setCellType(CellType.STRING);
		cel.setCellValue("FAIL");
		
		FileOutputStream fos=new FileOutputStream("C:\\Users\\Acer\\Desktop\\data\\register.xlsx");
		wb.write(fos);
		wb.close();
		System.out.println("=====Executed=====");
		

	}

}
