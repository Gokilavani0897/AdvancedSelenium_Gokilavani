package com.DemoWebShop_GenericUtility;

import java.io.File;
import java.io.IOException;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.io.FileHandler;
import org.openqa.selenium.support.ui.Select;

public class WebDriverUtility {

	public static void webpagescreenshot(WebDriver driver) throws IOException
	{
		TakesScreenshot ts= (TakesScreenshot) driver;
		File temp = ts.getScreenshotAs(OutputType.FILE);
		File dest = new File(FrameworkConstants.screenshotpath);
		FileHandler.copy(temp,dest);
	}
	
	public void webelementscreenshot(WebElement element) throws IOException
	
	{
		File temp = element.getScreenshotAs(OutputType.FILE);
		File dest = new File(FrameworkConstants.screenshotpath);
		FileHandler.copy(temp, dest);
		
	}
	
	public  void selectbyvisibletext(WebElement ele, String name)
	{
		Select sel = new Select(ele);
		sel.selectByVisibleText(name);
	}
	
	public static void javascriptclick(WebDriver driver, WebElement ele)
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", ele);
	}
	
	public static void javascriptScrollIntoView(WebDriver driver , WebElement ele)
	{
		JavascriptExecutor js = (JavascriptExecutor) driver;
		js.executeScript("arguments[0].scrollIntoView(true);", ele);
	}
	
	
	
	
	
	
	
	
	
	
	
	
	
	
	
}
