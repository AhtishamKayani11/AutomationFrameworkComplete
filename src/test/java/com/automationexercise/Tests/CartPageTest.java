package com.automationexercise.Tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.automationexercise.Pages.CartPage;
import com.automationexercise.Pages.HomePage;
import com.automationexercise.Pages.ProductsPage;
import com.automationexercise.base.BasePage;

public class CartPageTest extends BasePage {

	private HomePage homePage;
	private ProductsPage productsPage;
	private CartPage cartPage;

	@BeforeMethod
	public void testSetup() {
		homePage = new HomePage(getDriver());
		productsPage = new ProductsPage(getDriver());
		cartPage = new CartPage(getDriver());
	}

	@Test(priority = 11, description = "Verify Subscription in Cart page")
	public void verifySubscriptionOnCartPage() {

		Assert.assertTrue(homePage.isHomePageVisible(), "Home page should be visible.");

		// FIX: No need to initialize HomePage again. Use the instance variable.
		homePage.clickCart();
		cartPage.enterSubscriptionEmail(prop.getProperty("validEmail"));
		// Assert.assertTrue(cartPage.isSubscriptionSuccessVisible(), "Subscription
		// success message should be visible.");
	}

	@Test(priority = 12, description = "Add Products in Cart and verify their presence")
	public void addProductsInCart() {

		Assert.assertTrue(homePage.isHomePageVisible());

		productsPage = homePage.clickProducts();
		productsPage.addProductById("1");
		cartPage = productsPage.addProductByIdAndViewCart("2");

		Assert.assertTrue(cartPage.isProductVisibleInCart("1"), "Product 1 should be visible.");
		Assert.assertTrue(cartPage.isProductVisibleInCart("2"), "Product 2 should be visible.");
	}

	@Test(priority = 13, description = "Verify Product price and quantity")
	public void verifyProductDetailsInCart() {

		productsPage = homePage.clickProducts();
		productsPage.addProductToCartWithQuantity("1", "4");
		cartPage = productsPage.clickViewCart();

		Assert.assertEquals(cartPage.getProductQuantity("1"), "4", "Product quantity should be 4.");
		Assert.assertEquals(cartPage.getProductPrice("1"), "Rs. 500");
	}
}
