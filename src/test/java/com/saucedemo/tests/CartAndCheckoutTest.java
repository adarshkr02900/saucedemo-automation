package com.saucedemo.tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.CartPage;
import com.saucedemo.pages.CheckoutPage;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;

public class CartAndCheckoutTest extends BaseTest {
	
	@Test
	public void addToCartTest() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");
		
		ProductsPage productsPage = new ProductsPage(driver);
		Assert.assertEquals(productsPage.getPageTitle(),"Products");
		
		productsPage.ClickAddToCart();
		Assert.assertEquals(productsPage.getCartCount(), "1");
	}

		@Test
		public void endToEndCheckoutTest() {
		LoginPage loginPage = new LoginPage(driver);
		loginPage.login("standard_user", "secret_sauce");
		ProductsPage productsPage = new ProductsPage(driver);
		productsPage.ClickAddToCart();
		productsPage.ClickCartIcon();
		CartPage cartPage = new CartPage(driver);
		Assert.assertEquals(cartPage.getItemName(), "Sauce Labs Backpack");
		cartPage.clickCheckout();
		CheckoutPage checkoutPage = new CheckoutPage(driver);
		checkoutPage.enterFirstName("John");
		checkoutPage.enterLastName("Doe");
		checkoutPage.enterZipCode("110001");
		checkoutPage.clickContinue();
		checkoutPage.clickFinish();
		String successMsg = checkoutPage.getSuccessMessage();
		Assert.assertEquals(successMsg, "Thank you for your order!");

	}

}
