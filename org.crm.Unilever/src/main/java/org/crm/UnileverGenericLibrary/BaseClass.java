package org.crm.UnileverGenericLibrary;

import java.io.IOException;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.testng.Reporter;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import objectRepository.Homepage;
import objectRepository.LogInPage;

public class BaseClass {
	
	SelenuimUtility s =new SelenuimUtility();
	
	FileUtility f =new FileUtility();
	
	public static WebDriver driver;
	
	@BeforeSuite
	public void dbConnection() {
		Reporter.log("Database-Connected",true);
	}
	
	@BeforeTest
	public void launchingBrowser() throws IOException {
		driver= new ChromeDriver();
		s.maximize(driver);
		s.implicitWait(driver);
		String URL = f.readDataFromPropertyFile("url");
		driver.get(URL);
	}
	
	@BeforeMethod
	public void logIn() throws IOException {
		LogInPage lp=new LogInPage(driver);
		String UN=f.readDataFromPropertyFile("username");
		String PW=f.readDataFromPropertyFile("password");
		lp.logIn(driver, UN, PW);
	}
	
	@AfterMethod
	public void logOut(){
		Homepage h =new Homepage(driver);
		h.getLogout();
	}
	
	@AfterTest
	public void closingBrowser() {
		s.closeBrowser(driver);
	}
	
	@AfterSuite
	public void dbDisconncted() {
		Reporter.log("Database-Disconneded",true);
	}
	

}
