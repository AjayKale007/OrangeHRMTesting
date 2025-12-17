package com.crm.fileUtility;

import java.io.FileInputStream;
import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Sheet;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class ReadFromExcel{
	
	public static String readExcel(int row, int cols,String sh) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\ExcelFile\\loginModule.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet = wb.getSheet(sh);
		String data = sheet.getRow(row).getCell(cols).toString();	
		return data;
		
	
	}
	
	public static String readForAdmin(int row,int cols, String sh) throws EncryptedDocumentException, IOException {
		FileInputStream fis = new FileInputStream(".\\src\\test\\resources\\ExcelFile\\AdminModule.xlsx");
		Workbook wb = WorkbookFactory.create(fis);
		Sheet sheet =wb.getSheet(sh);
		String data = sheet.getRow(row).getCell(cols).toString();
		return sh;
	}

}
