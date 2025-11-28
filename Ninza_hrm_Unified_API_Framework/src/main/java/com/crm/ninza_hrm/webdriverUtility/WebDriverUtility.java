package com.crm.ninza_hrm.webdriverUtility;

import java.time.Duration;
import java.util.Set;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

/**
 * @author Subrat Kumar Sahoo This class contains all the reusable methods
 *         related to the browser actions.
 */
public class WebDriverUtility {

	/**
	 * This method is used to wait for elements to load.
	 * 
	 * @param driver
	 */
	public void implicitWait(WebDriver driver) {

		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(20));
	}

	public void explicitWait(WebDriver driver, WebElement element) {
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));

		wait.until(ExpectedConditions.elementToBeClickable(element));
	}

	public void switchToWindow(WebDriver driver, String expTitle) {
		Set<String> allIds = driver.getWindowHandles();

		for (String id : allIds) {
			driver.switchTo().window(id);

			String Acttitle = driver.getTitle();

			if (Acttitle.contains(expTitle))
				break;
		}
	}
}
