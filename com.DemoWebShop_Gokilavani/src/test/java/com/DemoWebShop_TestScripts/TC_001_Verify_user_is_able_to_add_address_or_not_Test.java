package com.DemoWebShop_TestScripts;

import java.io.IOException;

import org.apache.poi.EncryptedDocumentException;

import org.testng.annotations.Test;

import com.DemoWebShop_GenericUtility.Base_Test;
import com.DemoWebShop_GenericUtility.WebDriverUtility;
import com.DemoWebShop_POM.AddNewAddresses_Page;
import com.DemoWebShop_POM.Addresses_Page;
import com.DemoWebShop_POM.Home_Page;

public class TC_001_Verify_user_is_able_to_add_address_or_not_Test extends Base_Test {
	@Test
	public  void addaddress() throws EncryptedDocumentException, IOException, InterruptedException {
		WebDriverUtility.javascriptScrollIntoView(driver, Home_Page.getAddressbtn());
		Home_Page.getAddressbtn().click();

		Addresses_Page addresspage = new Addresses_Page(driver);
		addresspage.getAddnewbtn().click();

		AddNewAddresses_Page addnew = new AddNewAddresses_Page(driver);

		addnew.getFirstnametxtfld().sendKeys(f1.readdatafromexcelfile("Sheet1", 2, 0));
		addnew.getLastnametxtfld().sendKeys(f1.readdatafromexcelfile("Sheet1", 2, 1));
		addnew.getEmailtxtfld().sendKeys(f1.readdatafromexcelfile("Sheet1", 2, 2));
		addnew.getCompanytxtfld().sendKeys(f1.readdatafromexcelfile("Sheet1", 2, 3));

		webDriverUtility.selectbyvisibletext(addnew.getCountryid(), f1.readdatafromexcelfile("Sheet1", 2, 4));

		addnew.getCitytxtfld().sendKeys(f1.readdatafromexcelfile("Sheet1", 2, 5));
		addnew.getAddress1txtfld().sendKeys(f1.readdatafromexcelfile("Sheet1", 2, 6));
		addnew.getZipcodetxtfld().sendKeys(f1.readdatafromexcelfile("Sheet1", 2, 7));
		addnew.getPhonenumbertxtfld().sendKeys(f1.readdatafromexcelfile("Sheet1", 2, 8));
		addnew.getSavebtn().click();
		
//		Thread.sleep(2000);
//		driver.switchTo().alert().accept();
		

		Thread.sleep(2000);
		WebDriverUtility.webpagescreenshot(driver);

	}
}
