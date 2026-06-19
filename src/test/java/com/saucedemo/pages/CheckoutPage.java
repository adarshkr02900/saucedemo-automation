package com.saucedemo.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
	
	WebDriver driver;
	
	
	@FindBy(id = "first-name")
	WebElement txtFirstName;
	
	@FindBy(id = "last-name")
	WebElement txtLastName;
	
	@FindBy(id= "postal-code")
	WebElement txtZipCode;
	
	@FindBy (css="[data-test='continue']")
	WebElement btnContinue;
	
	@FindBy(css = "[data-test='finish']")
	WebElement btnFinish;
	
	@FindBy(className="complete-header")
	WebElement lblSuccessMessage;
	
	public CheckoutPage(WebDriver driver) {
		this.driver = driver;
		PageFactory.initElements(driver, this);
	}
	
	public void enterFirstName(String firstName) {
		txtFirstName.sendKeys(firstName);
	}
	public void enterLastName(String lastName) {
		txtLastName.sendKeys(lastName);
		}
		public void enterZipCode(String zipCode) {
		txtZipCode.sendKeys(zipCode);
		}

		public void clickContinue() {
			btnContinue.click();
		}
		public void clickFinish() {
			btnFinish.click();
		}

		public String getSuccessMessage() {
			return lblSuccessMessage.getText();
		}
}
