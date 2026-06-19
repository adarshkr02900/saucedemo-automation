package com.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ProductsPage {
	
	WebDriver driver;
	
	
	@FindBy (className = "title") 
	WebElement lblPageTitle;
	
	@FindBy(css = "[data-test='add-to-cart-sauce-labs-backpack']")
	WebElement btnAddToCart;

	@FindBy(css = ".shopping_cart_link")
	WebElement lnkCart;
	
	@FindBy(css = ".shopping_cart_badge")
	WebElement lblCartCount;
	
	
	public ProductsPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver,this);
		
	}
	
	public String getPageTitle() {
		return lblPageTitle.getText();
		}
	
	public void ClickAddToCart() {
		btnAddToCart.click();
	}
	public void ClickCartIcon() {
		lnkCart.click();
	}
	
	public String getCartCount() {
		return lblCartCount.getText();
	}
	
}
	
