package com.automationexercise.Tests;

import java.io.IOException;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.automationexercise.base.BasePage;
import com.automationexercise.Pages.HomePage;

public class HomeTests extends BasePage {

	private HomePage homePage;

	@BeforeMethod
	public void testSetup() {
		homePage = new HomePage(getDriver());
	}

	@Test(priority = 6, description = "Contact Us Form")
	public void contactUsForm() {
		homePage.clickContactUs();
		Assert.assertEquals(homePage.getGetInTouchHeaderText(), "GET IN TOUCH", "Get In Touch header is not visible.");

		String filePath = System.getProperty("user.dir") + prop.getProperty("contactFilePath");
		homePage.fillAndSubmitContactForm(prop.getProperty("contactName"), prop.getProperty("validEmail"),
				prop.getProperty("contactSubject"), prop.getProperty("contactMessage"), filePath);

		Assert.assertEquals(homePage.getContactFormSuccessMessage(),
				"Success! Your details have been submitted successfully.",
				"Contact form success message is incorrect.");
	}

	@Test(priority = 7, description = "Verify Test Cases Page")
	public void verifyTestCasesPage() {
		homePage.clickTestCases();
		Assert.assertEquals(getDriver().getCurrentUrl(), prop.getProperty("testCasesPage"),
				"URL of Test Cases page is incorrect.");
	}

	@Test(priority = 10, description = "Verify Subscription in home page")
	public void verifySubscriptionOnHomePage() {
		homePage.scrollToFooter();
		Assert.assertEquals(homePage.getSubscriptionHeaderText(), "SUBSCRIPTION",
				"Subscription header text is incorrect.");
		homePage.enterSubscriptionEmail(prop.getProperty("validEmail"));
		Assert.assertTrue(homePage.isSubscriptionSuccessVisible(), "Subscription success message should be visible.");
	}
}
