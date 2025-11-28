package com.crm.ninza_hrm.scenario2Test;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import com.crm.ninza_hrm.baseTest.BaseClass;
import com.crm.ninza_hrm.pomClasses.HomePage;
import com.crm.ninza_hrm.webdriverUtility.WebDriverUtility;

public class VerifyProjectInFrontEndTest extends BaseClass {
	WebDriverUtility wutil = new WebDriverUtility();

	@Test
	public void verifyProjectInFrontEndTest() throws InterruptedException {
		wutil.implicitWait(driver);
		String ProjectName = AddProjectInBackEndTest.projectname;

		HomePage hp = new HomePage(driver);

		/* Navigate to Projects Section */
		hp.navigateToProjects();

		Thread.sleep(5000);

		List<WebElement> rows = driver
				.findElements(By.xpath("//table[@class='table table-striped table-hover']/tbody/tr"));

		for (int i = 0; i < rows.size(); i++) {

			List<WebElement> columns = rows.get(i).findElements(By.tagName("td"));

			for (int j = 0; j < columns.size(); j++) {

				String cellText = columns.get(j).getText();

				if (cellText.equals(ProjectName)) {
					System.out.println(ProjectName + " is present in the UI Layer.");
					break;
				}
			}
		}

		Thread.sleep(5000);

	}
}
