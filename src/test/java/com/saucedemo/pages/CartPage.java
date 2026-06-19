package com.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {

	WebDriver driver;
	
	
	@FindBy (className= "inventory_item_name")
	WebElement lblItemName;
	
	@FindBy(css = "[data-test='checkout']")
	WebElement btnCheckout;
	
	public CartPage(WebDriver driver) {
		this.driver=driver;
		PageFactory.initElements(driver, this);
	}
	public String getItemName() {
		return lblItemName.getText();
				
	}
	
	public void clickCheckout() {
		btnCheckout.click();
	}
				
				
				
				
				
				
	
}
