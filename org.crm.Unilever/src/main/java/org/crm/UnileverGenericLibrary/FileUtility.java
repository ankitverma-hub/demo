package org.crm.UnileverGenericLibrary;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

import org.apache.poi.EncryptedDocumentException;
import org.apache.poi.ss.usermodel.Workbook;
import org.apache.poi.ss.usermodel.WorkbookFactory;

public class FileUtility implements Ipathconstant {
	
	public String readDataFromPropertyFile(String key) throws IOException {
		FileInputStream fis=new FileInputStream(Ipathconstant.filepath);
		Properties p=new Properties();
		p.load(fis);
		String data = p.getProperty(key);
		return data;
	}
	public String readDataFromExcelFile(String sheet,int row,int col) throws EncryptedDocumentException, IOException {
		FileInputStream fis=new FileInputStream(Ipathconstant.excelpath);
		Workbook wb = WorkbookFactory.create(fis);
		String data = wb.getSheet("OrgData").getRow(row).getCell(col).getStringCellValue();
		return data;
	}
}
