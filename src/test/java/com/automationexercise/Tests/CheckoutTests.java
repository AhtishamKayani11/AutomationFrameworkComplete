package com.automationexercise.Tests;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.automationexercise.base.BasePage;
import com.github.javafaker.Faker;
import com.automationexercise.Pages.CartPage;
import com.automationexercise.Pages.CheckoutPage;
import com.automationexercise.Pages.HomePage;
import com.automationexercise.Pages.ProductsPage;
import com.automationexercise.Pages.UserAccountPage;

public class CheckoutTests extends BasePage {
	private HomePage homePage;
	private ProductsPage productsPage;
	private CartPage cartPage;
	private CheckoutPage checkoutPage;
	private UserAccountPage userAccountPage;
	private Faker faker = new Faker();

	@BeforeMethod
	public void testSetup() {
		homePage = new HomePage(getDriver());
	}

	@Test(priority = 14, description = "Place Order: Register while Checkout")
	public void placeOrderRegisterWhileCheckout() {
		productsPage = homePage.clickProducts();
		productsPage.addProductById("1");
		cartPage = productsPage.clickViewCart();
		checkoutPage = cartPage.clickProceedToCheckout();
		userAccountPage = cartPage.clickRegisterLogin();

		String randomEmail = faker.internet().emailAddress();
		userAccountPage.enterSignupDetails(prop.getProperty("signupName"), randomEmail);
		userAccountPage.fillAccountInformation(prop.getProperty("validPassword"), prop.getProperty("firstName"),
				prop.getProperty("lastName"), prop.getProperty("address1"), "United States", prop.getProperty("state"),
				prop.getProperty("city"), prop.getProperty("zipcode"), prop.getProperty("mobileNumber"));
		homePage = userAccountPage.clickContinue();

		cartPage = homePage.clickCart();
		checkoutPage = cartPage.clickProceedToCheckout();

		checkoutPage.enterCommentAndPlaceOrder(prop.getProperty("orderComment"));
		checkoutPage.enterPaymentDetails(prop.getProperty("cardName"), prop.getProperty("cardNumber"),
				prop.getProperty("cardCVC"), prop.getProperty("cardExpiryMonth"), prop.getProperty("cardExpiryYear"));

		Assert.assertTrue(checkoutPage.isOrderSuccessMessageVisible(), "Order success message should be visible.");
	}

	@Test(priority = 15, description = "Place Order: Register before Checkout")
	public void placeOrderRegisterBeforeCheckout() {
		userAccountPage = homePage.clickSignupLogin();
		String randomEmail = faker.internet().emailAddress();
		userAccountPage.enterSignupDetails(prop.getProperty("signupName"), randomEmail);
		userAccountPage.fillAccountInformation(prop.getProperty("validPassword"), prop.getProperty("firstName"),
				prop.getProperty("lastName"), prop.getProperty("address1"), "United States", prop.getProperty("state"),
				prop.getProperty("city"), prop.getProperty("zipcode"), prop.getProperty("mobileNumber"));
		homePage = userAccountPage.clickContinue();

		productsPage = homePage.clickProducts();
		productsPage.addProductById("1");
		cartPage = productsPage.clickViewCart();
		checkoutPage = cartPage.clickProceedToCheckout();

		checkoutPage.enterCommentAndPlaceOrder(prop.getProperty("orderComment"));
		checkoutPage.enterPaymentDetails(prop.getProperty("cardName"), prop.getProperty("cardNumber"),
				prop.getProperty("cardCVC"), prop.getProperty("cardExpiryMonth"), prop.getProperty("cardExpiryYear"));

		Assert.assertTrue(checkoutPage.isOrderSuccessMessageVisible(), "Order success message should be visible.");
	}

	@Test(priority = 16, description = "Place Order: Login before Checkout")
	public void placeOrderLoginBeforeCheckout() {
		// First register a user to ensure we can log in
		userAccountPage = homePage.clickSignupLogin();
		String randomEmail = faker.internet().emailAddress();
		userAccountPage.enterSignupDetails(prop.getProperty("signupName"), randomEmail);
		userAccountPage.fillAccountInformation(prop.getProperty("validPassword"), prop.getProperty("firstName"),
				prop.getProperty("lastName"), prop.getProperty("address1"), "United States", prop.getProperty("state"),
				prop.getProperty("city"), prop.getProperty("zipcode"), prop.getProperty("mobileNumber"));
		homePage = userAccountPage.clickContinue();
		userAccountPage.clickLogout();

		// Now login and place order
		userAccountPage.login(randomEmail, prop.getProperty("validPassword"));
		productsPage = homePage.clickProducts();
		productsPage.addProductById("1");
		cartPage = productsPage.clickViewCart();
		checkoutPage = cartPage.clickProceedToCheckout();

		checkoutPage.enterCommentAndPlaceOrder(prop.getProperty("orderComment"));
		checkoutPage.enterPaymentDetails(prop.getProperty("cardName"), prop.getProperty("cardNumber"),
				prop.getProperty("cardCVC"), prop.getProperty("cardExpiryMonth"), prop.getProperty("cardExpiryYear"));

		Assert.assertTrue(checkoutPage.isOrderSuccessMessageVisible(), "Order success message should be visible.");
	}
}
