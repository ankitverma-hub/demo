package objectRepository;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class OrganizationPage {
	
	public OrganizationPage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath = "//img[@alt=\"Create Organization...\"]")
	private WebElement plusicon;
	
	@FindBy(name = "accountname")
	private WebElement orgNameTF;
	
	@FindBy(name = "website")
	private WebElement webSiteTF;
	
	@FindBy(name = "tickersymbol")
	private WebElement ticketTF;
	
	@FindBy(name = "account_name")
	private WebElement memberOfTF;
	
	@FindBy(name = "industry")
	private WebElement industryDD;
	
	@FindBy(name = "accounttype")
	private WebElement typeDD;
	
	@FindBy(xpath = "//input[@value=\"U\"]")
	private WebElement userRadioBtn;
	
	@FindBy(xpath = "//input[@value=\"T\"]")
	private WebElement groupRadioBtn;
	
	@FindBy(name = "assigned_group_id")
	private WebElement radioBtnDropdown;
	
	@FindBy(id = "account_no")
	private WebElement orgNo;
	
	@FindBy(id = "email1")
	private WebElement emailTF;
	
	@FindBy(id = "ownership")
	private WebElement ownershipTF;
	
	@FindBy(name = "rating")
	private WebElement ratingDD;
	
	@FindBy(name = "notify_owner")
	private WebElement nOcheckBox;
	
	@FindBy(name = "bill_street")
	private WebElement billAddress;
	
	@FindBy(name = "ship_street")
	private WebElement shipAddress;
	
	@FindBy(xpath = "//input[@accesskey=\"S\"]")
	private WebElement savebtn;
	
	@FindBy(xpath = "//input[@accesskey=\"X\"]")
	private WebElement cancelbtn;

	public WebElement getPlusicon() {
		return plusicon;
	}

	public WebElement getOrgNameTF() {
		return orgNameTF;
	}

	public WebElement getWebSiteTF() {
		return webSiteTF;
	}

	public WebElement getTicketTF() {
		return ticketTF;
	}

	public WebElement getMemberOfTF() {
		return memberOfTF;
	}

	public WebElement getIndustryDD() {
		return industryDD;
	}

	public WebElement getTypeDD() {
		return typeDD;
	}

	public WebElement getUserRadioBtn() {
		return userRadioBtn;
	}

	public WebElement getGroupRadioBtn() {
		return groupRadioBtn;
	}

	public WebElement getRadioBtnDropdown() {
		return radioBtnDropdown;
	}

	public WebElement getOrgNo() {
		return orgNo;
	}

	public WebElement getEmailTF() {
		return emailTF;
	}

	public WebElement getOwnershipTF() {
		return ownershipTF;
	}

	public WebElement getRatingDD() {
		return ratingDD;
	}

	public WebElement getnOcheckBox() {
		return nOcheckBox;
	}

	public WebElement getBillAddress() {
		return billAddress;
	}

	public WebElement getShipAddress() {
		return shipAddress;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}

	public WebElement getCancelbtn() {
		return cancelbtn;
	}
	
	public void createOrganization(WebDriver driver,String orgname,String websitename) {
		getPlusicon().click();
		getOrgNameTF().sendKeys(orgname);
		getWebSiteTF().sendKeys(websitename);
		
	}

}
