package com.automationexercise.Tests;

import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.automationexercise.Pages.HomePage;
import com.automationexercise.Pages.UserAccountPage;
import com.automationexercise.base.BasePage;
import com.github.javafaker.Faker;

public class UserAccountTests extends BasePage {

	private Faker faker = new Faker();
	private HomePage homePage;
	private UserAccountPage userAccountPage;

	@BeforeMethod
	public void testSetup() {
		homePage = new HomePage(getDriver());
		// userAccountPage = new UserAccountPage(getDriver());
	}

	@Test(priority = 1, description = "Verify Registration of User")
	public void registrationOfUser() {
		userAccountPage = homePage.clickSignupLogin();
		Assert.assertTrue(userAccountPage.isNewUserSignupVisible());

		String randomEmail = faker.internet().emailAddress();
		userAccountPage.enterSignupDetails(prop.getProperty("signupName"), randomEmail);

		// FIX: Added the missing "country" argument to the method call.
		userAccountPage.fillAccountInformation(prop.getProperty("validPassword"), prop.getProperty("firstName"),
				prop.getProperty("lastName"), prop.getProperty("address1"), "United States", // The missing country
																								// argument
				prop.getProperty("state"), prop.getProperty("city"), prop.getProperty("zipcode"),
				prop.getProperty("mobileNumber"));
		Assert.assertTrue(userAccountPage.isAccountCreatedHeaderVisible());

		homePage = userAccountPage.clickContinue();
		Assert.assertTrue(homePage.getLoggedInAsText().contains(prop.getProperty("signupName")));

		userAccountPage.clickDeleteAccount();
		Assert.assertTrue(userAccountPage.isAccountDeletedHeaderVisible());
		userAccountPage.clickContinue();
	}

	@Test(priority = 2, description = "Verify login after registration")
	public void loginAfterRegistration() {
		// --- 1. Register a new user ---
		userAccountPage = homePage.clickSignupLogin();
		String randomEmail = faker.internet().emailAddress();
		userAccountPage.enterSignupDetails(prop.getProperty("signupName"), randomEmail);
		userAccountPage.fillAccountInformation(prop.getProperty("validPassword"), prop.getProperty("firstName"),
				prop.getProperty("lastName"), prop.getProperty("address1"), "United States", prop.getProperty("state"),
				prop.getProperty("city"), prop.getProperty("zipcode"), prop.getProperty("mobileNumber"));
		homePage = userAccountPage.clickContinue();

		// --- 2. Log out ---
		userAccountPage.clickLogout();
		Assert.assertEquals(getDriver().getCurrentUrl(), prop.getProperty("loginPage"),
				"User should be on the login page after logout.");

		// --- 3. Log back in with the new credentials ---
		userAccountPage.login(randomEmail, prop.getProperty("validPassword"));
		Assert.assertTrue(homePage.getLoggedInAsText().contains(prop.getProperty("signupName")),
				"User should be logged in successfully.");

		// --- 4. Clean up by deleting the account ---
		userAccountPage.clickDeleteAccount();
		Assert.assertTrue(userAccountPage.isAccountDeletedHeaderVisible());
	}

	@Test(priority = 3, description = "Verify Logged-In with invalid credentials")
	public void invalidLoggedIn() {
		userAccountPage = homePage.clickSignupLogin();
		userAccountPage.login(faker.internet().emailAddress(), faker.internet().password());
		Assert.assertTrue(userAccountPage.getInvalidLoginError().contains("incorrect"));
	}

	@Test(priority = 4, description = "Verify logout functionality")
	public void logoutOfLoggedInUser() {
		// --- 1. Register a new user to ensure a logged-in state ---
		userAccountPage = homePage.clickSignupLogin();
		String randomEmail = faker.internet().emailAddress();
		userAccountPage.enterSignupDetails(prop.getProperty("signupName"), randomEmail);
		userAccountPage.fillAccountInformation(prop.getProperty("validPassword"), prop.getProperty("firstName"),
				prop.getProperty("lastName"), prop.getProperty("address1"), "United States", prop.getProperty("state"),
				prop.getProperty("city"), prop.getProperty("zipcode"), prop.getProperty("mobileNumber"));
		homePage = userAccountPage.clickContinue();
		Assert.assertTrue(homePage.getLoggedInAsText().contains(prop.getProperty("signupName")),
				"User should be logged in initially.");

		// --- 2. Log out and verify ---
		userAccountPage.clickLogout();
		Assert.assertEquals(getDriver().getCurrentUrl(), prop.getProperty("loginPage"),
				"User should be redirected to the login page after logout.");
	}

	@Test(priority = 5, description = "Verify registration with an existing email")
	public void registrationWithExistingEmailFails() {
		// --- PART 1: Register a new user successfully ---

		userAccountPage = homePage.clickSignupLogin();
		Assert.assertTrue(userAccountPage.isNewUserSignupVisible());

		// Generate and store a unique email for this test run
		String newUserName = faker.name().firstName();
		String uniqueEmail = faker.internet().emailAddress();

		userAccountPage.enterSignupDetails(newUserName, uniqueEmail);
		userAccountPage.fillAccountInformation(prop.getProperty("validPassword"), prop.getProperty("firstName"),
				prop.getProperty("lastName"), prop.getProperty("address1"), "United States", prop.getProperty("state"),
				prop.getProperty("city"), prop.getProperty("zipcode"), prop.getProperty("mobileNumber"));
		Assert.assertTrue(userAccountPage.isAccountCreatedHeaderVisible());

		homePage = userAccountPage.clickContinue();
		Assert.assertTrue(homePage.getLoggedInAsText().contains(newUserName),
				"User should be logged in after registration.");

		// Log out to start the duplicate registration attempt
		userAccountPage.clickLogout();
		Assert.assertEquals(getDriver().getCurrentUrl(), prop.getProperty("loginPage"),
				"User should be on the login page after logout.");

		// --- PART 2: Attempt to register with the SAME email ---

		// Navigate back to the signup page
		userAccountPage = homePage.clickSignupLogin();
		Assert.assertTrue(userAccountPage.isNewUserSignupVisible());

		// Use a new name but the exact same email from the first registration
		userAccountPage.enterSignupDetails(faker.name().firstName(), uniqueEmail);

		// Verify the expected error message
		Assert.assertEquals(userAccountPage.getEmailExistsError(), "Email Address already exist!",
				"Error message for existing email did not appear as expected.");

	}
}
