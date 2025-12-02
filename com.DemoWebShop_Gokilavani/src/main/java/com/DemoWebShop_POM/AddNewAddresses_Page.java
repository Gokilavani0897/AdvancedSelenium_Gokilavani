package com.DemoWebShop_POM;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AddNewAddresses_Page {
	
	public AddNewAddresses_Page(WebDriver driver)
	{
		PageFactory.initElements(driver,this);
	}
	
	@FindBy(id="Address_FirstName")
	private WebElement firstnametxtfld;
	
	@FindBy(id ="Address_LastName")
	private WebElement lastnametxtfld;
	
	@FindBy(id = "Address_Email")
	private WebElement emailtxtfld;
	
	@FindBy(id = "Address_Company")
	private WebElement companytxtfld;
	
	@FindBy(id = "Address_CountryId")
	private WebElement countryid;
	
	@FindBy(id= "Address_City")
	private WebElement citytxtfld;
	
	@FindBy(id = "Address_Address1")
	private WebElement address1txtfld;
	
	@FindBy(id= "Address_ZipPostalCode")
	private WebElement zipcodetxtfld;
	
	@FindBy(id = "Address_PhoneNumber")
	private WebElement phonenumbertxtfld;
	
	@FindBy(xpath = "//input[@value='Save']")
	private WebElement savebtn;


	public WebElement getFirstnametxtfld() {
		return firstnametxtfld;
	}

	public WebElement getLastnametxtfld() {
		return lastnametxtfld;
	}

	public WebElement getEmailtxtfld() {
		return emailtxtfld;
	}

	public WebElement getCompanytxtfld() {
		return companytxtfld;
	}
	
	
    public WebElement getCountryid() {
		return countryid;
	}

	public WebElement getCitytxtfld() {
		return citytxtfld;
	}

	public WebElement getAddress1txtfld() {
		return address1txtfld;
	}

	public WebElement getZipcodetxtfld() {
		return zipcodetxtfld;
	}
	public WebElement getPhonenumbertxtfld() {
		return phonenumbertxtfld;
	}

	public WebElement getSavebtn() {
		return savebtn;
	}
	
	
	
	
	

}
