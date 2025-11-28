package com.crm.ninza_hrm.pomClasses;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import com.crm.ninza_hrm.fileUtility.JavaUtility;

/**
 * @author Subrat Kumar Sahoo
 * 
 * This page contains all the webelen]ments related to the CreateProjectPage.
 */
public class CreateProjectPage {

	JavaUtility jutil=new JavaUtility();
	
	@FindBy(xpath="//input[@name='projectName']")
	private WebElement projectNameTextField;
	
	@FindBy(xpath="//input[@name='teamSize']")
	private WebElement teamSizeTextField;
	
	
	@FindBy(xpath="//input[@name='createdBy']")
	private WebElement projectManagerTextField;
	
	@FindBy(xpath="//label[text()='Project Status* ']/following-sibling::select[@name='status']")
	private WebElement projectStatusDropDown;
	
	@FindBy(xpath="//input[@value='Add Project']")
	private WebElement addProjectButton;
	
	@FindBy(xpath="//input[@value='Cancel']")
	private WebElement cancelButton;
	
	@FindBy(xpath="//div[@role='alert']")
	private WebElement alertMessage;
	
	@FindBy(xpath="//button[@aria-label='close']")
	private WebElement closeIcon;
	
	public CreateProjectPage(WebDriver driver) {
		
		PageFactory.initElements(driver, this);
	}

	public WebElement getProjectNameTextField() {
		return projectNameTextField;
	}

	public WebElement getTeamSizeTextField() {
		return teamSizeTextField;
	}

	public WebElement getProjectManagerTextField() {
		return projectManagerTextField;
	}

	public WebElement getProjectStatusDropDown() {
		return projectStatusDropDown;
	}
	
	public WebElement getAddProjectButton() {
		return addProjectButton;
	}
	
	public WebElement getCancelButton()
	{
		return cancelButton;
	}

	public WebElement getCloseIcon() {
		return closeIcon;
	}

	public WebElement getAlertMessage() {
		return alertMessage;
	}

	public String createProject(String projectName,String createdBy,String projectStatus)
	{
		
		String sprojectName=projectName+jutil.getRandomNumber();
		
		projectNameTextField.sendKeys(sprojectName);
		
//		teamSizeTextField.sendKeys("0");
		
		projectManagerTextField.sendKeys(createdBy);
		
		Select sel=new Select(projectStatusDropDown);
		
		sel.selectByValue(projectStatus);
		
		addProjectButton.click();
		
		return sprojectName;
	
	}
	
	public void captureAlertMessage()
	{
		
		
		String alert=alertMessage.getText();
		
		System.out.println(alert);
		
		closeIcon.click();
		
		
	}
	
	
	
}
