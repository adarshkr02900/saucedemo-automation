package com.saucedemo.utils;

import java.io.FileInputStream;

import org.apache.poi.xssf.usermodel.XSSFSheet;
import org.apache.poi.xssf.usermodel.XSSFWorkbook;

public class ExcelUtil {
	public static Object[][] getData(String path ,String sheetName)
	throws Exception{
		
		FileInputStream fis = new FileInputStream(path);
		XSSFWorkbook workbook = new XSSFWorkbook(fis);
		XSSFSheet sheet = workbook.getSheet(sheetName);
		
		
		int rowCount = sheet.getLastRowNum();
		int colCount = sheet.getRow(0).getLastCellNum();
		
		Object [][] data = new Object[rowCount][colCount];
		for (int i = 1;i<=rowCount;i++) {
			for (int j = 0;j < colCount;j++) {
				data[i-1][j]=sheet.getRow(i)
						.getCell(j).getStringCellValue();
				}
		}
		workbook.close();
		return data;
	}

}
