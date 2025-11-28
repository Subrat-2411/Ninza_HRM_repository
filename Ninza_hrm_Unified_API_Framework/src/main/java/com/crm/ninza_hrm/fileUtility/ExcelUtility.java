package com.crm.ninza_hrm.fileUtility;

import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;

import org.apache.poi.ss.usermodel.Cell;
import org.apache.poi.ss.usermodel.Row;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

/**
 * @author Subrat Kumar Sahoo This class contains all the reusable methods
 *         related to Excel.
 */
public class ExcelUtility {

	 String path = "./src/test/resources/TestData/Ninza_HRM_Data.xlsx";

	/**
	 * This method is used to get the no of rows present in the specified excel
	 * sheet.
	 * 
	 * @param sheetName
	 * @return
	 * @throws IOException
	 */
	public int getRowCount(String sheetName) throws IOException {

		FileInputStream fis = new FileInputStream(path);

		Workbook wb = WorkbookFactory.create(fis);

		int rowCount = wb.getSheet(sheetName).getLastRowNum();

		wb.close();

		return rowCount;
	}

	/**
	 * This method is used to get the String data from Excel.
	 * 
	 * @param sheetName
	 * @param rowNum
	 * @param colNum
	 * @return
	 * @throws IOException
	 */
	public String getStringDataFromExcelFile(String sheetName, int rowNum, int colNum) throws IOException {

		FileInputStream fis = new FileInputStream(path);

		Workbook wb = WorkbookFactory.create(fis);

		String data = wb.getSheet(sheetName).getRow(rowNum).getCell(colNum).toString();

		wb.close();

		return data;
	}
	
	/**
	 * This method is used to get the int data from Excel.
	 * @param sheetName
	 * @param rowNum
	 * @param colNum
	 * @return
	 * @throws IOException
	 */
	public int getIntDataFromExcelFile(String sheetName, int rowNum, int colNum) throws IOException {
		
		
		FileInputStream fis = new FileInputStream(path);

		Workbook wb = WorkbookFactory.create(fis);

		int data = (int) wb.getSheet(sheetName).getRow(rowNum).getCell(colNum).getNumericCellValue();

		wb.close();

		return data;
	}
	
	/**
	 * This method is used to set data into Excel.
	 * @param sheetName
	 * @param rowNum
	 * @param colNum
	 * @param value
	 * @throws IOException
	 */
	public void setDataIntoExcel(String sheetName,int rowNum,int colNum,String value) throws IOException
	{
		
		FileInputStream fis=new FileInputStream(path);
		
		Workbook wb = WorkbookFactory.create(fis);
		
		Sheet sh=wb.getSheet(sheetName);
		
		Row row=sh.getRow(rowNum);
		
		if(row==null)
		{
			row=sh.createRow(rowNum);
		}
		else
		{
			Cell cell=row.createCell(colNum);
			
			if(cell==null)
			{
				cell=row.createCell(colNum);
				
				cell.setCellValue(value);
			}
		}
		
		FileOutputStream fos=new FileOutputStream(path);
		
		wb.write(fos);
		wb.close();
		
		
	}

}
