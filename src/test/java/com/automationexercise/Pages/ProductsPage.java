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

public class ProductsPage {

	private WebDriver driver;
	private WebDriverWait wait;
	private JavascriptExecutor js;

	// --- Locators ---
	private By allProductsHeader = By.xpath("//h2[text()='All Products']");
	private By firstProductViewLink = By.xpath("//a[@href='/product_details/1']");
	private By productNameDetail = By.xpath("//div[@class='product-details']//h2");
	private By productCategoryDetail = By.xpath("//div[@class='product-details']//p[contains(text(), 'Category')]");
	private By productPriceDetail = By.xpath("//div[@class='product-details']//span/span");
	private By searchInput = By.id("search_product");
	private By submitSearchButton = By.id("submit_search");
	private By searchedProductsHeader = By.xpath("//h2[text()='Searched Products']");
	private By continueShoppingButton = By.xpath("//button[text()='Continue Shopping']");
	private By viewCartLink = By.xpath("//u[text()='View Cart']");
	private By productQuantityInput = By.id("quantity");
	private By addToCartButtonOnDetailsPage = By.xpath("//button[@type='button' and contains(@class, 'cart')]");

	public ProductsPage(WebDriver driver) {
		this.driver = driver;
		this.wait = new WebDriverWait(driver, BasePage.EXPLICIT_WAIT_TIMEOUT);
		this.js = (JavascriptExecutor) driver;
	}

	private By addToCartButtonById(String productId) {
		return By.xpath("//a[@data-product-id='" + productId + "']");
	}

	public void viewFirstProduct() {
		js.executeScript("window.scrollBy(0, 500);");
		driver.findElement(firstProductViewLink).click();
	}

	public void searchForProduct(String productName) {
		driver.findElement(searchInput).sendKeys(productName);
		driver.findElement(submitSearchButton).click();
	}

	public void addProductById(String productId) {
		js.executeScript("window.scrollBy(0, 500);");
		driver.findElement(addToCartButtonById(productId)).click();
		wait.until(ExpectedConditions.visibilityOfElementLocated(continueShoppingButton)).click();
	}

	public void addProductToCartWithQuantity(String productId, String quantity) {
		driver.get("https://automationexercise.com/product_details/" + productId);
		WebElement quantityField = driver.findElement(productQuantityInput);
		quantityField.clear();
		quantityField.sendKeys(quantity);
		driver.findElement(addToCartButtonOnDetailsPage).click();
	}

	public CartPage clickViewCart() {
		wait.until(ExpectedConditions.visibilityOfElementLocated(viewCartLink)).click();
		return new CartPage(driver);
	}

	// --- Data Retrieval for Assertions ---
	public boolean isAllProductsVisible() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(allProductsHeader)).isDisplayed();
	}

	public CartPage addProductByIdAndViewCart(String productId) {
		js.executeScript("window.scrollBy(0, 500);");
		driver.findElement(addToCartButtonById(productId)).click();
		return clickViewCart();
	}

	public String getProductName() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(productNameDetail)).getText();
	}

	public boolean isProductCategoryVisible() {
		return driver.findElement(productCategoryDetail).isDisplayed();
	}

	public boolean isProductPriceVisible() {
		return driver.findElement(productPriceDetail).isDisplayed();
	}

	public boolean isSearchedProductsVisible() {
		return wait.until(ExpectedConditions.visibilityOfElementLocated(searchedProductsHeader)).isDisplayed();
	}
}