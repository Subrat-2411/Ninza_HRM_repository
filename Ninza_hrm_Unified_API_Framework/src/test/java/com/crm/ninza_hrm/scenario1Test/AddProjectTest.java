package com.crm.ninza_hrm.scenario1Test;

import java.io.IOException;
import java.sql.SQLException;

import org.openqa.selenium.By;
import org.testng.annotations.Test;

import com.crm.ninza_hrm.baseTest.BaseClass;
import com.crm.ninza_hrm.fileUtility.ExcelUtility;
import com.crm.ninza_hrm.fileUtility.FileUtility;
import com.crm.ninza_hrm.pomClasses.CreateProjectPage;
import com.crm.ninza_hrm.pomClasses.HomePage;
import com.crm.ninza_hrm.webdriverUtility.WebDriverUtility;

public class AddProjectTest extends BaseClass {

	WebDriverUtility wutil=new WebDriverUtility();
	
	ExcelUtility eutil = new ExcelUtility();

	FileUtility futil = new FileUtility();

	static String projectID;
	
	static String createdProjectName ;

	@Test
	public void addProjectTest() throws IOException, SQLException {
		
		wutil.implicitWait(driver);

		/* reading Data from Excel */
		String projectName = eutil.getStringDataFromExcelFile("createProject", 1, 0);

		String createdBy = eutil.getStringDataFromExcelFile("createProject", 1, 1);

		String projectStatus = eutil.getStringDataFromExcelFile("createProject", 1, 2);

		HomePage hp = new HomePage(driver);

		/* Navigate to Projects Section and Creating a Project */
		hp.navigateToProjects();
		
		hp.getCreateProjectIcon().click();

		CreateProjectPage create = new CreateProjectPage(driver);

		createdProjectName = create.createProject(projectName, createdBy, projectStatus);

		/* Verifying the Created Project */
		create.captureAlertMessage();

		projectID = driver
				.findElement(
						By.xpath("//tr[@class='tr']/td[text()='" + createdProjectName + "']/preceding-sibling::td"))
				.getText();

		System.out.println(
				projectID + " ------>  " + createdProjectName + " ----->  " + createdBy + " ----> " + projectStatus);


	}
}
