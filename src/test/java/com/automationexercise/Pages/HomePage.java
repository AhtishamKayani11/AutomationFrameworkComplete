package com.automationexercise.Pages;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.automationexercise.base.BasePage;

public class HomePage {
	private WebDriver driver;
	private WebDriverWait wait;
	private JavascriptExecutor js;

	// --- Locators ---
	private By contactUsLink = By.linkText("Contact us");
	private By testCasesLink = By.linkText("Test Cases");
	private By productsLink = By.xpath("//a[contains(@href,'/products')]");
	private By signupLoginLink = By.linkText("Signup / Login");
	private By cartLink = By.xpath("//a[contains(@href,'/view_cart')]");
	private By loggedInAsText = By.xpath("//*[contains(text(),'Logged in as')]");
	private By homePageSlider = By.id("slider");

	// Subscription
	private By subscriptionHeader = By.xpath("//h2[text()='Subscription']");
	private By subscriptionEmailInput = By.id("susbscribe_email");
	private By subscriptionSubmitButton = By.id("subscribe");
	private By subscriptionSuccessMessage = By.id("success-subscribe");

	// Contact Form
	private By getInTouchHeader = By.xpath("//h2[text()='Get In Touch']");
	private By contactNameInput = By.name("name");
	private By contactEmailInput = By.name("email");
	private By contactSubjectInput = By.name("subject");
	private By contactMessageInput = By.name("message");
	private By contactUploadFileInput = By.name("upload_file");
	private By contactSubmitButton = By.name("submit");
	private By contactSuccessMessage = By.xpath("//div[@class='status alert alert-success']");

	public HomePage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, BasePage.EXPLICIT_WAIT_TIMEOUT);
		this.js = (JavascriptExecutor) driver;
	}

	// --- Page Actions that return other Page Objects ---
	public UserAccountPage clickSignupLogin() {
		driver.findElement(signupLoginLink).click();
		return new UserAccountPage(driver);
	}

	public ProductsPage clickProducts() {
		driver.findElement(productsLink).click();
		return new ProductsPage(driver);
	}

	public CartPage clickCart() {
		driver.findElement(cartLink).click();
		return new CartPage(driver);
	}

	public void clickContactUs() {
		driver.findElement(contactUsLink).click();
	}

	public void clickTestCases() {
		driver.findElement(testCasesLink).click();
	}

	public void scrollToFooter() {
		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	}

	// --- Data Retrieval for Assertions ---
	public boolean isHomePageVisible() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(homePageSlider)).isDisplayed();
	}

	public String getLoggedInAsText() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(loggedInAsText)).getText();
	}

	public String getSubscriptionHeaderText() {
		return driver.findElement(subscriptionHeader).getText();
	}

	public void enterSubscriptionEmail(String email) {
		driver.findElement(subscriptionEmailInput).sendKeys(email);
		driver.findElement(subscriptionSubmitButton).click();
	}

	public boolean isSubscriptionSuccessVisible() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(subscriptionSuccessMessage)).isDisplayed();
	}

	public String getGetInTouchHeaderText() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(getInTouchHeader)).getText();
	}

	public void fillAndSubmitContactForm(String name, String email, String subject, String message, String filePath) {
		driver.findElement(contactNameInput).sendKeys(name);
		driver.findElement(contactEmailInput).sendKeys(email);
		driver.findElement(contactSubjectInput).sendKeys(subject);
		driver.findElement(contactMessageInput).sendKeys(message);
		driver.findElement(contactUploadFileInput).sendKeys(filePath);
		driver.findElement(contactSubmitButton).click();
		driver.switchTo().alert().accept();
	}

	public String getContactFormSuccessMessage() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(contactSuccessMessage)).getText();
	}
}
