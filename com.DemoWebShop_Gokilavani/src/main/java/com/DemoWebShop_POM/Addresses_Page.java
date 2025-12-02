package com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class Addresses_Page {
	
	public Addresses_Page(WebDriver driver)
	{
		PageFactory.initElements(driver, this);
	}
	
	@FindBy(xpath="//input[@value='Add new']")
	private WebElement addnewbtn;
	
	
	@FindBy(xpath="//input[@value='Delete']")
	private WebElement deletebtn;
	
	

	public WebElement getDeletebtn() {
		return deletebtn;
	}



	public WebElement getAddnewbtn() {
		return addnewbtn;
	}
	
	
	
}
