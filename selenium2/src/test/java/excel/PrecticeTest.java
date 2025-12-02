package excel;

import java.io.FileInputStream;
import java.io.FileOutputStream;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.CellType;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class PrecticeTest {

	public static void main(String[] args) throws Throwable {
		FileInputStream fis=new FileInputStream("./testscriptdata/register.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		Sheet sh=wb.getSheet("org");
		Row row=sh.getRow(7);
		Cell cel=row.createCell(4);
		cel.setCellType(CellType.STRING);
		cel.setCellValue("Jyothi");
		
		FileOutputStream fos=new FileOutputStream("./testscriptdata/register.xlsx");
		wb.write(fos);		
		wb.close();
	}

}
