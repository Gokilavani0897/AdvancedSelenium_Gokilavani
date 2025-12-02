package com.DemoWebShop_GenericUtility;

public interface FrameworkConstants 
{
	
    JavaUtility JavaUtility = new JavaUtility();
	
	static final String propertyfilepath ="./src/test/resources/TestData/data.properties";
	
	static final String excelpath ="./src/test/resources/TestData/webshop.xlsx";
	
	static final  String screenshotpath ="./screenshots/" + JavaUtility. localdataandtime()+ ".png";
	
	static final  String reportspath = "./reports/" + JavaUtility.localdataandtime()+ ".html";
}
