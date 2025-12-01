package com.automationexercise.Pages;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.List;
import java.util.Properties;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;

import com.automationexercise.base.BasePage;

public class CartPage {
	private WebDriver driver;
	private WebDriverWait wait;
	private JavascriptExecutor js;

	// --- Locators ---
	private By subscriptionHeader = By.xpath("//h2[text()='Subscription']");
	private By subscriptionEmailInput = By.id("susbscribe_email");
	private By subscriptionSubmitButton = By.id("subscribe");
	private By subscriptionSuccessMessage = By.id("success-subscribe");
	private By proceedToCheckoutButton = By.linkText("Proceed To Checkout");
	private By registerLoginLink = By.xpath("//u[text()='Register / Login']");

	private By emptyCartMessage = By.xpath("//b[text()='Cart is empty!']");

	// --- Dynamic Locators ---
	private By productRowById(String productId) {
		return By.id("product-" + productId);
	}

	private By productPriceById(String productId) {
		return By.xpath("//tr[@id='product-" + productId + "']//td[@class='cart_price']/p");
	}

	private By productQuantityById(String productId) {
		return By.xpath("//tr[@id='product-" + productId + "']//button[@class='disabled']");
	}

	private By removeProductButtonById(String productId) {
		return By.xpath("//tr[@id='product-" + productId + "']//a[@class='cart_quantity_delete']");
	}

	public CartPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, BasePage.EXPLICIT_WAIT_TIMEOUT);
		this.js = (JavascriptExecutor) driver;
	}

	// --- Page Actions ---
	public void enterSubscriptionEmail(String email) {
		driver.findElement(subscriptionEmailInput).sendKeys(email);
		driver.findElement(subscriptionSubmitButton).click();
	}

	public CheckoutPage clickProceedToCheckout() {
		driver.findElement(proceedToCheckoutButton).click();
		return new CheckoutPage(driver);
	}

	public UserAccountPage clickRegisterLogin() {
		driver.findElement(registerLoginLink).click();
		return new UserAccountPage(driver);
	}

	public void removeProductById(String productId) {
		driver.findElement(removeProductButtonById(productId)).click();
	}

	public void scrollToFooter() {
		js.executeScript("window.scrollTo(0, document.body.scrollHeight)");
	}

	// --- Data Retrieval for Assertions ---
	public boolean isProductVisibleInCart(String productId) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(productRowById(productId))).isDisplayed();
	}

	public String getProductQuantity(String productId) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(productQuantityById(productId))).getText();
	}

	public String getSubscriptionHeaderText() {
		return driver.findElement(subscriptionHeader).getText();
	}

	public String getProductPrice(String productId) {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(productPriceById(productId))).getText();
	}

	public boolean isSubscriptionSuccessVisible() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(subscriptionSuccessMessage)).isDisplayed();
	}

	public boolean isCartEmpty() {
		// The explicit wait handles the delay for the DOM to update after an item is
		// removed.
		return wait.until(ExpectedConditions.visibilityOfElementLocated(emptyCartMessage)).isDisplayed();
	}
}
