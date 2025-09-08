package org.crm.UnileverForPractice;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.crm.UnileverGenericLibrary.FileUtility;
import org.testng.annotations.Test;

public class Demo  {
	@Test
	public void demo() throws EncryptedDocumentException, IOException{
	FileUtility f=new FileUtility();
	String data1 = f.readDataFromExcelFile("OrgData", 1, 1);
	String data2 = f.readDataFromExcelFile("OrgData", 2, 1);
	System.out.println(data1);
	System.out.println(data2);
	}
}
