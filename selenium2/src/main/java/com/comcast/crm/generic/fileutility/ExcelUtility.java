package com.comcast.crm.generic.fileutility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ExcelUtility {
	public String getDataFromExcel(String SheetName,int rowNum, int celNum) throws Throwable {
		FileInputStream fis =new FileInputStream("./testscriptdata/register.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		String data = wb.getSheet(SheetName).getRow(rowNum).getCell(celNum).getStringCellValue();	
		return data;
	}

	public int getRowCount(String sheetName) throws Throwable {
		FileInputStream fis=new FileInputStream("./testscriptdata/register.xlsx");
		Workbook wb=WorkbookFactory.create(fis);
		int rowCount = wb.getSheet(sheetName).getLastRowNum();	
		return rowCount;
	}
	public void setDataIntoExcel(String sheetName, int rowNUm,int celNum, String data) throws Throwable, IOException {
		
		FileInputStream fis=new FileInputStream("./testscriptdata/register.xlsx");
	    Workbook wb=WorkbookFactory.create(fis);
	    wb.getSheet(sheetName).getRow(rowNUm).createCell(celNum).setCellValue(data);
	    
	    FileOutputStream fos=new FileOutputStream("./testscriptdata/register.xlsx");
	    wb.write(fos);
	    wb.close();
	}	    
}
