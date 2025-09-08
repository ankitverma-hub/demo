package objectRepository;

import org.crm.UnileverGenericLibrary.SelenuimUtility;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Homepage {
	
	public Homepage(WebDriver driver) {
		PageFactory.initElements(driver, this);
	}
	@FindBy(linkText = "Calendar")
	private WebElement calendar;
	
	@FindBy(linkText = "Leads")
	private WebElement leads;
	
	@FindBy(linkText = "Organizations")
	private WebElement organization;
	
	@FindBy(linkText = "Contacts")
	private WebElement contact;
	
	@FindBy (linkText = "Products")
	private WebElement product;
	
	@FindBy(linkText = "Documents")
	private WebElement documents;
	
	@FindBy(linkText = "Dashboard")
	private WebElement dashboard;
	
	public WebElement getLogout() {
		return logout;
	}

	@FindBy(xpath = "src=\"themes/softed/images/user.PNG\"")
	private WebElement logout;
	
	@FindBy(linkText = "Sign Out")
	private WebElement signout;

	public WebElement getSignout() {
		return signout;
	}

	public WebElement getCalendar() {
		return calendar;
	}

	public WebElement getLeads() {
		return leads;
	}

	public WebElement getOrganization() {
		return organization;
	}

	public WebElement getContact() {
		return contact;
	}

	public WebElement getProduct() {
		return product;
	}

	public WebElement getDocuments() {
		return documents;
	}

	public WebElement getDashboard() {
		return dashboard;
	}
	
	public void createOrg(WebDriver driver) {
		getOrganization().click();
	}
	
	
	public void homePage(WebDriver driver) {
		WebElement element = getLogout();
		SelenuimUtility s =new SelenuimUtility();
		s.mouseHover(driver, element);
		getSignout().click();
	}
	
	
}
