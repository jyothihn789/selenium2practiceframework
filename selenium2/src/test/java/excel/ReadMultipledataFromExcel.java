package excel;

import java.io.FileInputStream;

import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadMultipledataFromExcel {

	public static void main(String[] args) throws Throwable {
		
		FileInputStream fis=new FileInputStream("C:\\Users\\Acer\\Desktop\\data\\Book1.xlsx");
		//step2:Open workbook in read mode
		Workbook wb = WorkbookFactory.create(fis);
		//step3:get the control of the sheet
		Sheet sh = wb.getSheet("contact");
		int rowCount = sh.getLastRowNum();		
		{
		
		for(int i=1; i<=rowCount;i++) {
		Row row = sh.getRow(i);
			
		String coloumn1Data = row.getCell(0).toString();
		String coloumn2Data = row.getCell(1).toString();
		
		//System.out.println(coloumn1Data);
		//System.out.println(coloumn2Data);
		//For concatenation
		System.out.println(coloumn1Data +"\t" + coloumn2Data);
		wb.close();

	}
			

   }
}
}
