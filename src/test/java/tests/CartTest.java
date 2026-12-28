package tests;

import base.BaseTest;
import components.Header;
import components.InventoryItemComponent;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;
import pages.*;
import utils.TestData;

import java.time.Duration;
import java.util.ArrayList;
import java.util.List;

public class CartTest extends BaseTest {
    private LoginPage loginPage;
    private InventoryPage inventoryPage;
    private SingleItemPage singleItemPage;
    private CartPage cartPage;
    private CheckoutStepOnePage checkoutStepOnePage;
    private CheckoutStepTwoPage checkoutStepTwoPage;
    private CheckoutCompletePage checkoutCompletePage;
    String itemName;
    String itemPrice;
    String itemName2;
    String itemPrice2;

    @BeforeMethod
    public void testSetUp() throws InterruptedException {

        loginPage = new LoginPage(driver);
        inventoryPage = new InventoryPage(driver);
        cartPage = new CartPage(driver);
        checkoutStepOnePage = new CheckoutStepOnePage(driver);
        checkoutStepTwoPage = new CheckoutStepTwoPage(driver);
        checkoutCompletePage = new CheckoutCompletePage(driver);

        loginPage.login(TestData.validUsername, TestData.validPassword);

        List<WebElement> chosenRandomItems = new ArrayList<>();
        InventoryItemComponent item = inventoryPage.getInventoryItemComponent(chosenRandomItems);
        itemName = item.getItemName();
        itemPrice = item.getItemPrice();
        item.clickAddToCartButton();

        InventoryItemComponent item2 = inventoryPage.getInventoryItemComponent(chosenRandomItems);
        itemName2 = item2.getItemName();
        itemPrice2 = item2.getItemPrice();
        item2.clickAddToCartButton();

        inventoryPage.getHeader().clickCartIcon();
          Assert.assertTrue(inventoryPage.getHeader().getPageTitle().contains("Cart"));
    }

    @Test
    public void canDeleteAllItemsFromCart(){
        cartPage.removeAllItemsFromCart();
          Assert.assertFalse(inventoryPage.getHeader().isCartBadgeVisible());
          Assert.assertTrue(cartPage.getItemNames().isEmpty());
    }

    @Test
    public void canFinishOrderFromCartPageWithTwoItemsInCart(){
           Assert.assertTrue(inventoryPage.getHeader().isCartBadgeVisible());
        cartPage.clickCheckoutButton();
           Assert.assertTrue(checkoutStepOnePage.isCheckoutInfoContainer());
           Assert.assertTrue(inventoryPage.getHeader().getPageTitle().contains("Information"));
        checkoutStepOnePage.inputFirstnameField();
        checkoutStepOnePage.inputLastnameField();
        checkoutStepOnePage.inputPostalCodeField();
        checkoutStepOnePage.clickContinueButton();
           Assert.assertTrue(inventoryPage.getHeader().getPageTitle().contains("Overview"));
           Assert.assertTrue(checkoutStepTwoPage.getItemNamesText().contains(itemName) && checkoutStepTwoPage.getItemNamesText().contains(itemName2));
           Assert.assertTrue(checkoutStepTwoPage.getItemPricesText().contains(itemPrice) && checkoutStepTwoPage.getItemPricesText().contains(itemPrice2));
        double expectedTotal = Double.parseDouble(itemPrice.replace("$", ""))
                + Double.parseDouble(itemPrice2.replace("$", ""));
        double actualTotal = Double.parseDouble(
                checkoutStepTwoPage.getItemPriceFromTotalText().replace("Item total: $", ""));
        Assert.assertEquals(actualTotal, expectedTotal, 0.001);
        checkoutStepTwoPage.clickFinishButton();
            Assert.assertTrue(checkoutCompletePage.getCorrectIcon().isDisplayed());
            Assert.assertTrue(inventoryPage.getHeader().getPageTitle().contains("Complete"));
        checkoutCompletePage.clickBackHomeButton();
            Assert.assertFalse(inventoryPage.getInventoryItems().isEmpty());
            Assert.assertFalse(inventoryPage.getHeader().isCartBadgeVisible());
    }

    @Test(groups = "known-bugs")
    public void canNotCheckoutWithEmptyCart() {  // Test pada jer mozemo da kliknemo na Checkout i on nas vodi na CheckoutStepOnePage, iako ne bi smelo jer je korpa prazna
        cartPage.removeAllItemsFromCart();
        Assert.assertFalse(inventoryPage.getHeader().isCartBadgeVisible());
        cartPage.clickCheckoutButton();
        Assert.assertTrue(inventoryPage.getHeader().getPageTitle().contains("Cart"), "User left the Cart page with an empty cart and is on: " + inventoryPage.getHeader().getPageTitle());
    }

}