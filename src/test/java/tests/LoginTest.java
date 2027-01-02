package tests;

import base.BaseTest;
import utils.TestData;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.InventoryPage;
import pages.LoginPage;

public class LoginTest  extends BaseTest {

    private LoginPage loginPage;

    @BeforeMethod
    public void testSetUp() {
        loginPage = new LoginPage(driver);
    }

    @Test(priority = 1)
    public void canLoginWithValidCredentials() {
        InventoryPage inventoryPage = new InventoryPage(driver);
        Assert.assertTrue(loginPage.isLoginContainerDisplayed());

        loginPage.login(System.getenv("USERNAME"), System.getenv("PASSWORD"));
        shortWait.until(ExpectedConditions.urlToBe(TestData.INVENTORY_URL));

        Assert.assertEquals(driver.getCurrentUrl(), TestData.INVENTORY_URL);// neku vrstu ove asertacije smo vec imali u waitu
        Assert.assertTrue(inventoryPage.getHeader().isCartIconDisplayed());
        Assert.assertEquals(inventoryPage.getButtonText(), "Add to cart");
    }

    @Test(priority = 2)
    public void canNotLoginWithInvalidUsername() {
        loginPage.login(TestData.invalidUsername, System.getenv("PASSWORD"));
        verifyFailedLogin();
    }

    @Test(priority = 3)
    public void canNotLoginWithInvalidPassword() {
        loginPage.login(System.getenv("USERNAME"), TestData.invalidPassword);
        verifyFailedLogin();
    }

    @Test(priority = 4)
    public void canNotLoginWithEmptyUsernameField() {
        loginPage.login("", System.getenv("PASSWORD"));
        verifyFailedLogin();
    }

    @Test(priority = 5)
    public void canNotLoginWithEmptyPasswordField() {
        loginPage.login(System.getenv("USERNAME"), "");
        verifyFailedLogin();
    }

    @Test(priority = 6)
    public void canNotLoginWithEmptyUsernameAndPasswordFields() {
        loginPage.login("", "");
        verifyFailedLogin();
    }

    private void verifyFailedLogin() {
        Assert.assertEquals(driver.getCurrentUrl(), TestData.BASE_URL);
        Assert.assertTrue(loginPage.isErrorMessageDisplayed());
        Assert.assertTrue(loginPage.isLoginButtonDisplayed());
    }

}