package com.automationexercise.Tests;

import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import com.automationexercise.Pages.HomePage;
import com.automationexercise.Pages.ProductsPage;
import com.automationexercise.base.BasePage;

public class ProductsTests extends BasePage {

	private HomePage homePage;
	private ProductsPage productsPage;

	@BeforeMethod
	public void testSetup() {
		homePage = new HomePage(getDriver());
	}

	@Test(priority = 8, description = "Verify All Products and product detail page")
	public void verifyAllProductsAndDetailPage() {
		Assert.assertTrue(homePage.isHomePageVisible(), "Home page is not visible.");

		productsPage = homePage.clickProducts();
		Assert.assertTrue(productsPage.isAllProductsVisible(), "All Products header is not visible.");

		productsPage.viewFirstProduct();
		Assert.assertEquals(productsPage.getProductName(), prop.getProperty("productName"),
				"Product name is incorrect.");
		Assert.assertTrue(productsPage.isProductCategoryVisible(), "Product category is not visible.");
		Assert.assertTrue(productsPage.isProductPriceVisible(), "Product price is not visible.");
	}

	@Test(priority = 9, description = "Search Product")
	public void searchProduct() {
		Assert.assertTrue(homePage.isHomePageVisible(), "Home page is not visible.");

		productsPage = homePage.clickProducts();
		Assert.assertTrue(productsPage.isAllProductsVisible(), "All Products header is not visible.");

		productsPage.searchForProduct(prop.getProperty("productSearchTerm"));
		Assert.assertTrue(productsPage.isSearchedProductsVisible(), "Searched Products header is not visible.");
	}
}
