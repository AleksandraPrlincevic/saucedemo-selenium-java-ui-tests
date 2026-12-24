package tests;

import base.BaseTest;
import pages.CartPage;
import pages.SingleItemPage;
import utils.TestData;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import components.Header;
import pages.InventoryPage;
import pages.LoginPage;

import java.time.Duration;

public class LoginTest  extends BaseTest {

    private LoginPage loginPage;
    private InventoryPage inventoryPage;

    @BeforeMethod
    public void testSetUp() {

        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
    }


    @Test(priority = 1)
    public void canLoginWithValidCredentials() {

        Assert.assertEquals(inventoryPage.getHeader().logoText.getText(), "Swag Labs");

        loginPage.inputInUsernameField(TestData.validUsername);
        loginPage.inputInPasswordField(TestData.validPassword);
        loginPage.clickLoginButton();

        shortWait.until(ExpectedConditions.urlToBe("https://www.saucedemo.com/inventory.html"));

        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://www.saucedemo.com/inventory.html"; // neku vrstu ove asertacije smo vec imali u waitu
        Assert.assertEquals(actualURL, expectedURL);

        Assert.assertTrue(inventoryPage.getHeader().cartIcon.isDisplayed());

        Assert.assertEquals(inventoryPage.addToCartButton.getText(), "Add to cart");
    }

    @Test(priority = 10)
    public void canNotLoginWithInvalidUsername() {

        Assert.assertEquals(inventoryPage.getHeader().logoText.getText(), "Swag Labs");

        loginPage.inputInUsernameField(TestData.invalidUsername);
        loginPage.inputInPasswordField(TestData.validPassword);
        loginPage.clickLoginButton();

        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://www.saucedemo.com/";
        Assert.assertEquals(actualURL, expectedURL);

        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    @Test(priority = 20)
    public void canNotLoginWithInvalidPassword() {

        Assert.assertEquals(inventoryPage.getHeader().logoText.getText(), "Swag Labs");

        loginPage.inputInUsernameField(TestData.validUsername);
        loginPage.inputInPasswordField(TestData.invalidPassword);
        loginPage.clickLoginButton();

        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://www.saucedemo.com/";
        Assert.assertEquals(actualURL, expectedURL);

        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    @Test(priority = 22)
    public void canNotLoginWithEmptyUsernameField() {

        Assert.assertEquals(inventoryPage.getHeader().logoText.getText(), "Swag Labs");

        loginPage.inputInUsernameField("");
        loginPage.inputInPasswordField(TestData.validPassword);
        loginPage.clickLoginButton();

        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://www.saucedemo.com/";
        Assert.assertEquals(actualURL, expectedURL);

        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    @Test(priority = 24)
    public void canNotLoginWithEmptyPasswordField() {

        Assert.assertEquals(inventoryPage.getHeader().logoText.getText(), "Swag Labs");

        loginPage.inputInUsernameField(TestData.validUsername);
        loginPage.inputInPasswordField("");
        loginPage.clickLoginButton();

        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://www.saucedemo.com/";
        Assert.assertEquals(actualURL, expectedURL);

        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

    @Test(priority = 26)
    public void canNotLoginWithEmptyUsernameAndPasswordFields() {

        Assert.assertEquals(inventoryPage.getHeader().logoText.getText(), "Swag Labs");

        loginPage.inputInUsernameField("");
        loginPage.inputInPasswordField("");
        loginPage.clickLoginButton();

        String actualURL = driver.getCurrentUrl();
        String expectedURL = "https://www.saucedemo.com/";
        Assert.assertEquals(actualURL, expectedURL);

        Assert.assertTrue(loginPage.errorMessage.isDisplayed());
        Assert.assertTrue(loginPage.loginButton.isDisplayed());
    }

}