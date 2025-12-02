package com.DemoWebShop_GenericUtility;

import java.io.IOException;
import java.time.Duration;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.AfterTest;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;
import org.testng.annotations.BeforeTest;

import com.DemoWebShop_POM.Home_Page;
import com.DemoWebShop_POM.Login_Page;
import com.DemoWebShop_POM.Welcome_Page;
import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;

public class Base_Test {
	public  WebDriver driver;
	public static  WebDriver sdriver;
	public Fileutility f1 = new Fileutility();
	public ExtentSparkReporter spark;
	public ExtentReports report;
	public ExtentTest test;
	public Welcome_Page welcomepage;
	public Login_Page loginpage;
	public Home_Page HomePage;
	public WebDriverUtility webDriverUtility = new WebDriverUtility();

	@BeforeSuite
	public void beforesuite() {
		System.out.println("@Database Connected");
	}

	@BeforeTest
	public void beforetest() {
		System.out.println("@ preconditions");
		spark = new ExtentSparkReporter(FrameworkConstants.reportspath);
		report = new ExtentReports();
		report.attachReporter(spark);
		test = report.createTest("Address");
	}

	@BeforeClass
	public void beforeclass() throws IOException {
		System.out.println("@Launch Browser");

		String browser = Fileutility.readdatafrompropertyfile("browsername");
		String url = Fileutility.readdatafrompropertyfile("url");
		
		
//	run throw cmd    
//		String browser = System.getProperty("browsername");
//		String url = System.getProperty("url");
		

		if (browser.equalsIgnoreCase("chrome")) {
			driver = new ChromeDriver();
		} else if (browser.equalsIgnoreCase("edge")) {
			driver = new EdgeDriver();
		} else {
			System.out.println("Enter valid browser name");
		}
		sdriver = driver;
		driver.manage().window().maximize();
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(15));
		driver.get(url);
	}

	@BeforeMethod
	public void beforemethod() throws IOException {
		System.out.println("@login");

		welcomepage = new Welcome_Page(driver);
		welcomepage.getLoginlink().click();

		loginpage = new Login_Page(driver);
		loginpage.getEmailtextfield().sendKeys(Fileutility.readdatafrompropertyfile("username"));
		loginpage.getPasswordtextfield().sendKeys(Fileutility.readdatafrompropertyfile("password"));
		loginpage.getLoginbtn().click();

		HomePage = new Home_Page(driver);

	}

	@AfterMethod
	public void aftermethod() {
		System.out.println("@Logout");
		HomePage.getLogoutbtn().click();
	}

	@AfterClass
	public void afterclass() throws InterruptedException {
		System.out.println("@Close Browser");
		Thread.sleep(3000);
		driver.quit();
	}

	@AfterTest
	public void aftertest() {
		System.out.println("@Post conditions");
	}

	@AfterSuite
	public void aftersuite() {
		System.out.println("@Database Disconnected");
	}

}
