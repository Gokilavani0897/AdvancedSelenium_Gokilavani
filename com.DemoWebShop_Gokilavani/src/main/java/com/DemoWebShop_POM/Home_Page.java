package com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Home_Page {
	
	 public Home_Page(WebDriver driver)
	 {
		PageFactory.initElements(driver, this); 
	 }
	 @FindBy(xpath= "//a[text()='Log out']")
	 private WebElement logoutbtn;
	 
	 @FindBy(partialLinkText = "Addresses")
	 private static  WebElement addressbtn;

	 public WebElement getLogoutbtn() {
		 return logoutbtn;
	 }

	 public static WebElement getAddressbtn() {
		 return addressbtn;
	 }
	 
	 
	 
	

}
