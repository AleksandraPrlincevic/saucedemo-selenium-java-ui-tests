package pages;

import base.BasePage;
import components.Header;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;

public class SingleItemPage extends BasePage {
    private Header header;
    public SingleItemPage(WebDriver driver) {
        super(driver);
        header = new Header(driver);
    }
    public Header getHeader(){
        return header;
    }
    //-----------------------------Lokatori-------------------------

    @FindBy(id="add-to-cart")
    public WebElement addToCartButton;

    @FindBy(id="remove")
    public WebElement removeButton;

    @FindBy(id="back-to-products")
    public WebElement backToProductsLink;

    @FindBy(css = ".inventory_details_name.large_size")
    WebElement singleItemName;

    @FindBy(className ="inventory_details_price")
    WebElement singleItemPrice;

 //---------------------------------Metode za testiranje--------------------

    public void clickAddToCartButton(){
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton));
        addToCartButton.click();
    }

    public void clickRemoveButton(){
        wait.until(ExpectedConditions.elementToBeClickable(removeButton));
        removeButton.click();
    }
    public String getSingleItemName(){
        return singleItemName.getText();
    }

    public String getSingleItemPrice(){
        return singleItemPrice.getText();
    }
}
