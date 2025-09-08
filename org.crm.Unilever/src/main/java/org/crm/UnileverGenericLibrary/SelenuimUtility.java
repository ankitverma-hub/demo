package org.crm.UnileverGenericLibrary;

import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;

public class SelenuimUtility {
	
	
	public void maximize(WebDriver driver) {
	driver.manage().window().maximize();
	}
	
	public void implicitWait(WebDriver driver) {
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
	}
	
	public void closeBrowser(WebDriver driver) {
		driver.close();
	}
	
	public void mouseHover(WebDriver driver,WebElement element) {
		Actions a = new Actions(driver);
		a.moveToElement(element);
	}
}
