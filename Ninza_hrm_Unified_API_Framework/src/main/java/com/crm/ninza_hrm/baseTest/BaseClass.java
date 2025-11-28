package com.crm.ninza_hrm.baseTest;

import java.io.IOException;
import java.sql.SQLException;
import java.util.HashMap;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import com.crm.ninza_hrm.fileUtility.DataBaseUtility;
import com.crm.ninza_hrm.fileUtility.FileUtility;
import com.crm.ninza_hrm.pomClasses.HomePage;
import com.crm.ninza_hrm.pomClasses.LoginPage;

/**
 * @author Subrat Kumar Sahoo
 * This class contains all the pre-conditions and post-conditions related to the FrontEnd Test Scripts.
 */
public class BaseClass {

	public DataBaseUtility dutil=new DataBaseUtility();
	
	FileUtility futil=new FileUtility();
	
	public static WebDriver driver;
	@BeforeSuite
	public void getdataBaseConnection() throws SQLException, IOException
	{
		
		dutil.getDBConnection();
		
		
	}
	
	@BeforeClass
	public void openBrowser() throws IOException
	{
		final ChromeOptions options = new ChromeOptions();

		final Map<String, Object> prefs = new HashMap<>();
		
		prefs.put("credentials_enable_service", false);
		
		prefs.put("profile.password_manager_enabled", false);
		
		// Below is Important
		prefs.put("profile.password_manager_leak_detection", false);

		options.setExperimentalOption("prefs", prefs);

		

		String browser=futil.getDataFromPropertyFile("browswer");
		
		if(browser.equals("chrome"))
			driver=new ChromeDriver(options);
		
		else if(browser.equals("edge"))
			driver=new EdgeDriver();
		
		else if(browser.equals("firefox"))
			driver=new FirefoxDriver();	
		
		else 
			
			driver=new ChromeDriver(options);
		
		driver.manage().window().maximize();
		
		driver.get(futil.getDataFromPropertyFile("url"));
		
		
		
		
	}
	
	@BeforeMethod
	public void login() throws IOException, InterruptedException
	{
		
		LoginPage lp=new LoginPage(driver);
		
		lp.login();
		
	}
	
	@AfterClass
	public void logoutAndCloseBrowser()
	{
		HomePage hp=new HomePage(driver);
		
		hp.logout();
		
		driver.close();
		
	}
	
	@AfterSuite
	public void closeDBConnection()
	{
		dutil.closeDBConnection();
	}
}
