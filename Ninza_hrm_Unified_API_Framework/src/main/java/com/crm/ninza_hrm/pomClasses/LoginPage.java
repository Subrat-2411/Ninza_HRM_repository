package com.crm.ninza_hrm.pomClasses;

import java.io.IOException;
import java.util.Map;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import com.crm.ninza_hrm.fileUtility.FileUtility;

/**
 * @author Subrat Kumar Sahoo
 * 
 * This page contains all the webelements related to Login Page.
 */
public class LoginPage {
	
	FileUtility futil=new FileUtility();

	
	@FindBy(xpath="//input[@id='username']")
	private WebElement userName;
	
	@FindBy(xpath="//input[@id='inputPassword']")
	private WebElement password;
	
	@FindBy(xpath="//button[@type='submit']")
	private WebElement signInButton;
	
	public LoginPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}

	public WebElement getUserName() {
		return userName;
	}

	public WebElement getPassword() {
		return password;
	}
	
	public WebElement getsignInButton()
	{
		return signInButton;
	}
	
	public void login() throws IOException, InterruptedException
	{
		userName.sendKeys(futil.getDataFromPropertyFile("userName"));
		
		password.sendKeys(futil.getDataFromPropertyFile("password"));
		
		signInButton.click();
		
		
	}
	
	
}
