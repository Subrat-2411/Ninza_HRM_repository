package com.crm.ninza_hrm.pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

/**
 * @author Subrat Kumar Sahoo
 * 
 * This page contains all the webelments related to the HomePage.
 */
public class HomePage {

	@FindBy(xpath="//a[text()='Projects']")
	private WebElement projectsLink;
	
	
	@FindBy(xpath="//a[text()='Employees']")
	private WebElement employeesLink;
	
	@FindBy(xpath="//span[text()='Create Project']")
	private WebElement createProjectIcon;
	
	@FindBy(xpath="//*[name()='svg' and @data-icon='right-from-bracket']")
	private WebElement logoutIcon;

	
	
	public HomePage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);

	}


	public WebElement getProjectsLink() {
		return projectsLink;
	}


	public WebElement getEmployeesLink() {
		return employeesLink;
	}


	public WebElement getLogoutIcon() {
		return logoutIcon;
	}
	
	public WebElement getCreateProjectIcon()
	{
		return createProjectIcon;
	}
	
	public void logout()
	{
		logoutIcon.click();
	}
	
	public void navigateToProjects()
	{
		projectsLink.click();
		
	}
	
	
	
	
	
}
