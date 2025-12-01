package com.automationexercise.Pages;

import static org.testng.Assert.assertEquals;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.AssertJUnit;

import com.automationexercise.base.BasePage;
import com.github.javafaker.Faker;

public class CheckoutPage {

	private WebDriver driver;
	private WebDriverWait wait;

	// --- Locators ---
	private By deliveryAddressFullName = By.xpath("//ul[@id='address_delivery']/li[2]");
	private By deliveryAddressStreet = By.xpath("//ul[@id='address_delivery']/li[4]");
	private By deliveryAddressCityStateZip = By.xpath("//ul[@id='address_delivery']/li[6]");
	private By commentTextArea = By.name("message");
	private By placeOrderButton = By.linkText("Place Order");

	// Payment
	private By nameOnCardInput = By.name("name_on_card");
	private By cardNumberInput = By.name("card_number");
	private By cvcInput = By.name("cvc");
	private By expiryMonthInput = By.name("expiry_month");
	private By expiryYearInput = By.name("expiry_year");
	private By payAndConfirmButton = By.id("submit");
	private By orderSuccessMessage = By
			.xpath("//p[contains(text(),'Congratulations! Your order has been confirmed!')]");

	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, BasePage.EXPLICIT_WAIT_TIMEOUT);
	}

	public void enterCommentAndPlaceOrder(String comment) {
		driver.findElement(commentTextArea).sendKeys(comment);
		driver.findElement(placeOrderButton).click();
	}

	// This method now takes all data as parameters
	public void enterPaymentDetails(String name, String cardNum, String cvc, String month, String year) {
		driver.findElement(nameOnCardInput).sendKeys(name);
		driver.findElement(cardNumberInput).sendKeys(cardNum);
		driver.findElement(cvcInput).sendKeys(cvc);
		driver.findElement(expiryMonthInput).sendKeys(month);
		driver.findElement(expiryYearInput).sendKeys(year);
		driver.findElement(payAndConfirmButton).click();
	}

	// --- Data Retrieval for Assertions ---
	public String getDeliveryName() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(deliveryAddressFullName)).getText();
	}

	public String getDeliveryAddress() {
		return driver.findElement(deliveryAddressStreet).getText();
	}

	public String getDeliveryCityStateZip() {
		return driver.findElement(deliveryAddressCityStateZip).getText();
	}

	public boolean isOrderSuccessMessageVisible() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(orderSuccessMessage)).isDisplayed();
	}
}
