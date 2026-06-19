package com.saucedemo.tests;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import com.saucedemo.base.BaseTest;
import com.saucedemo.pages.LoginPage;
import com.saucedemo.pages.ProductsPage;
import com.saucedemo.utils.ExcelUtil;

public class LoginTest extends BaseTest { // inherits driver from BaseTest
@DataProvider(name = "loginData") // feeds data to @Test below
public Object[][] getData() throws Exception {
String path = System.getProperty("user.dir")
+ "/testdata/LoginData.xlsx";
return ExcelUtil.getData(path, "Sheet1");
}
@Test(dataProvider = "loginData") // runs 3 times - once per Excel row
public void loginTest(String username,
String password,
String expected) {
LoginPage loginPage = new LoginPage(driver);
loginPage.login(username, password);
if (expected.equals("success")) {
// Positive test: check Products page loads
ProductsPage productsPage = new ProductsPage(driver);
String actualTitle = productsPage.getPageTitle();
Assert.assertEquals(actualTitle, "Products");
} else {
// Negative test: check error message appears
String errorMsg = loginPage.getErrorMessage();
boolean hasError =
errorMsg.contains("Username and password do not match")
|| errorMsg.contains("locked out");
Assert.assertTrue(hasError);
}
}
}