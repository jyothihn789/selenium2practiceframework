package excel;

import java.io.FileInputStream;

import java.io.IOException;

//import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadDataFromExcel {

	public static void main(String[] args) throws Throwable, IOException  {
		//Step1: get the excel path location & java object of the physical excelfile
		FileInputStream fis=new FileInputStream("C:\\Users\\Acer\\Desktop\\data\\register.xlsx");
		
		//step2:Open workbook in read mode
		Workbook wb = WorkbookFactory.create(fis);
		
		//step3:get the control of the sheet
		Sheet sh = wb.getSheet("org");
		
		//step4:get the control of the 1st row
		Row row = sh.getRow(1);
		
		//step5:get the control of the 2nd cell & read the string data
		//String data = row.getCell(3).getStringCellValue(); or
		//String data = cel.getStringCellValue(); or
		String data=row.getCell(3).toString();
		System.out.println(data);
		
		//step:6 close the workbook
		wb.close();

	}

}
