package createOrganization;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;
import org.crm.UnileverGenericLibrary.BaseClass;
import org.crm.UnileverGenericLibrary.FileUtility;
import org.testng.annotations.Test;

import objectRepository.Homepage;
import objectRepository.OrganizationPage;

public class Createorg extends BaseClass{
	
	
	@Test
	public void createOrg() throws EncryptedDocumentException, IOException, InterruptedException {
		FileUtility f=new FileUtility();
		
		Homepage h=new Homepage(driver);

		h.getOrganization().click();
		OrganizationPage op = new OrganizationPage(driver);
		String data1=f.readDataFromExcelFile("OrgData", 1, 0);
		String data2 = f.readDataFromExcelFile(data1, 1, 1);
		op.createOrganization(driver,data1,data2);
		Thread.sleep(5000);
			
	}
}
