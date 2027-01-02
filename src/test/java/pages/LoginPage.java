package pages;

import base.BasePage;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

//-----------------------Lokatori-----------------------------------

    @FindBy(id="user-name")
    public WebElement usernameField;

    @FindBy(id="password")
    public WebElement passwordField;

    @FindBy(id="login-button")
    public WebElement loginButton;

    @FindBy(id="login_button_container")
    public WebElement loginContainer;

// ---------------------jos Lokatora za Asertacije --------------------------


    @FindBy(className = "error-button")
    public WebElement errorMessage;


    //----------------------------Metode za testiranje----------------------------

    public void inputInUsernameField(String username){
        wait.until(ExpectedConditions.elementToBeClickable(usernameField));
        usernameField.clear();
        usernameField.sendKeys(username);
    }

    public void inputInPasswordField(String password){
        wait.until(ExpectedConditions.elementToBeClickable(passwordField));
        passwordField.clear();
        passwordField.sendKeys(password);
    }

    public void clickLoginButton(){
        wait.until(ExpectedConditions.elementToBeClickable(loginButton));
        loginButton.click();
    }

    public void login(String username, String password){
        inputInUsernameField(username);
        inputInPasswordField(password);
        clickLoginButton();
    }

    public boolean isErrorMessageDisplayed(){
        return errorMessage.isDisplayed();
    }
    public boolean isLoginButtonDisplayed(){
        return loginButton.isDisplayed();
    }
    public boolean isLoginContainerDisplayed() {
        return loginContainer.isDisplayed();
    }
}
