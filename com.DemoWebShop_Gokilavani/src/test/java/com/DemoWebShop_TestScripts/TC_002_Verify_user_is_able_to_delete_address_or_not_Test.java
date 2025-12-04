package com.DemoWebShop_TestScripts;




import java.io.IOException;

import org.testng.annotations.Test;

import com.DemoWebShop_GenericUtility.Base_Test;
import com.DemoWebShop_GenericUtility.WebDriverUtility;
import com.DemoWebShop_POM.Addresses_Page;
import com.DemoWebShop_POM.Home_Page;


public class TC_002_Verify_user_is_able_to_delete_address_or_not_Test  extends Base_Test {

	
	@Test
	public void deleteaddress() throws InterruptedException, IOException
	{
		WebDriverUtility.javascriptScrollIntoView(driver , Home_Page.getAddressbtn());
		Home_Page.getAddressbtn().click();

		Addresses_Page addresspage = new Addresses_Page(driver);
		addresspage.getDeletebtn().click();
		
		Thread.sleep(2000);
		driver.switchTo().alert().accept();
		
		Thread.sleep(2000);
		WebDriverUtility.webpagescreenshot(driver);
		System.out.println("Delete Address");
		
		
	}
}
