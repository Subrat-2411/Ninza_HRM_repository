package com.crm.ninza_hrm.scenario3Test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.ninza_hrm.baseTest.BaseClass;
import com.crm.ninza_hrm.pomClasses.CreateProjectPage;
import com.crm.ninza_hrm.pomClasses.HomePage;
import com.crm.ninza_hrm.webdriverUtility.WebDriverUtility;

public class DeleteProjectInFrontendTest extends BaseClass {

	WebDriverUtility wutil=new WebDriverUtility();
	@Test
	public void deleteProjectTest() throws InterruptedException {
		
		CreateProjectPage create = new CreateProjectPage(driver);
		
		wutil.implicitWait(driver);

		String projectNAME = AddProjectInDatabaseTest.projectName;

		HomePage hp = new HomePage(driver);

		/* Navigate to Projects Section */
		hp.navigateToProjects();

		// table[@class='table table-striped table-hover']/tbody/tr[3]/td[2]

		List<WebElement> rows = driver
				.findElements(By.xpath("//table[@class='table table-striped table-hover']/tbody/tr"));

		for (int i = 0; i < rows.size(); i++) {
			List<WebElement> columns = rows.get(i).findElements(By.tagName("td"));

			for (int j = 0; j < columns.size(); j++) {
				if (columns.get(j).getText().equals(projectNAME)) {
					System.out.println(projectNAME + " is present in the UI Layer.");

					driver.findElement(By.xpath("//td[text()='" + projectNAME + "']/ancestor::tr//i[@title='Delete']"))
							.click();
					
					driver.findElement(By.xpath("//input[@value='Delete']")).click();
					
					create.captureAlertMessage();
					
					System.out.println("Project is Deleted Successfully.");

					break; // break inner loop
				}
			}

		}

	}

}
