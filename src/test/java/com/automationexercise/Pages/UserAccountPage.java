package com.automationexercise.Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import com.automationexercise.base.BasePage;

public class UserAccountPage {

	private WebDriver driver;
	private WebDriverWait wait;
	private JavascriptExecutor js;

	// --- Locators ---
	private By newUserSignupHeader = By.xpath("//h2[text()='New User Signup!']");
	private By signupNameInput = By.name("name");
	private By signupEmailInput = By.xpath("//input[@data-qa='signup-email']");
	private By signupButton = By.xpath("//button[@data-qa='signup-button']");

	private By loginEmailInput = By.xpath("//input[@data-qa='login-email']");
	private By loginPasswordInput = By.xpath("//input[@data-qa='login-password']");
	private By loginButton = By.xpath("//button[@data-qa='login-button']");
	private By invalidLoginErrorText = By.xpath("//p[contains(text(),'incorrect!')]");
	private By emailExistsErrorText = By.xpath("//p[text()='Email Address already exist!']");

	private By titleRadioMr = By.id("id_gender1");
	private By passwordInput = By.id("password");
	private By daysSelect = By.id("days");
	private By monthsSelect = By.id("months");
	private By yearsSelect = By.id("years");
	private By firstNameInput = By.id("first_name");
	private By lastNameInput = By.id("last_name");
	private By address1Input = By.id("address1");
	private By countrySelect = By.id("country");
	private By stateInput = By.id("state");
	private By cityInput = By.id("city");
	private By zipcodeInput = By.id("zipcode");
	private By mobileNumberInput = By.id("mobile_number");
	private By createAccountButton = By.xpath("//button[@data-qa='create-account']");

	private By accountCreatedHeader = By.xpath("//b[text()='Account Created!']");
	private By continueButton = By.xpath("//a[@data-qa='continue-button']");
	private By deleteAccountLink = By.linkText("Delete Account");
	private By accountDeletedHeader = By.xpath("//b[text()='Account Deleted!']");
	private By logoutLink = By.linkText("Logout");

	public UserAccountPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, BasePage.EXPLICIT_WAIT_TIMEOUT);
		this.js = (JavascriptExecutor) driver;
	}

	private void scrollAndClick(By locator) {
		WebElement element = wait.until(ExpectedConditions.presenceOfElementLocated(locator));
		js.executeScript("arguments[0].scrollIntoView({block: 'center'});", element);
		wait.until(ExpectedConditions.elementToBeClickable(element)).click();
	}

	private void selectFromDropdownByValue(By locator, String value) {
		WebElement dropdownElement = driver.findElement(locator);
		Select select = new Select(dropdownElement);
		select.selectByValue(value);
	}

	public void enterSignupDetails(String name, String email) {
		driver.findElement(signupNameInput).sendKeys(name);
		driver.findElement(signupEmailInput).sendKeys(email);
		scrollAndClick(signupButton);
	}

	public void fillAccountInformation(String password, String fName, String lName, String address, String country,
			String state, String city, String zipcode, String mobile) {
		driver.findElement(titleRadioMr).click();
		driver.findElement(passwordInput).sendKeys(password);
		selectFromDropdownByValue(daysSelect, "10");
		selectFromDropdownByValue(monthsSelect, "5");
		selectFromDropdownByValue(yearsSelect, "1990");
		driver.findElement(firstNameInput).sendKeys(fName);
		driver.findElement(lastNameInput).sendKeys(lName);
		driver.findElement(address1Input).sendKeys(address);
		selectFromDropdownByValue(countrySelect, country);
		driver.findElement(stateInput).sendKeys(state);
		driver.findElement(cityInput).sendKeys(city);
		driver.findElement(zipcodeInput).sendKeys(zipcode);
		driver.findElement(mobileNumberInput).sendKeys(mobile);
		scrollAndClick(createAccountButton);
	}

	public HomePage clickContinue() {
		scrollAndClick(continueButton);
		return new HomePage(driver);
	}

	public void clickDeleteAccount() {
		scrollAndClick(deleteAccountLink);
	}

	public void login(String email, String password) {
		driver.findElement(loginEmailInput).sendKeys(email);
		driver.findElement(loginPasswordInput).sendKeys(password);
		scrollAndClick(loginButton);
	}

	public void clickLogout() {
		scrollAndClick(logoutLink);
	}

	public boolean isNewUserSignupVisible() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(newUserSignupHeader)).isDisplayed();
	}

	public boolean isAccountCreatedHeaderVisible() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(accountCreatedHeader)).isDisplayed();
	}

	public boolean isAccountDeletedHeaderVisible() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(accountDeletedHeader)).isDisplayed();
	}

	public String getInvalidLoginError() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(invalidLoginErrorText)).getText();
	}

	public String getEmailExistsError() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(emailExistsErrorText)).getText();
	}
}
