package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class LogInPage extends BasePage {

    private By usernameInputField = By.id("user-name");
    private By passwordInputField = By.id("password");
    private By loginBtn = By.id("login-button");
    private By errorMsg = By.cssSelector("[data-test='error']");
    private By example = By.id("example");

    public LogInPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public void validLogInAction(){
        type(usernameInputField, "standard_user");
        driver.findElement(passwordInputField).sendKeys("secret_sauce");
        click(loginBtn);
    }

    public void logInAction(String enterUserName, String enterPassword){
        type(usernameInputField, enterUserName);
        driver.findElement(passwordInputField).sendKeys(enterPassword);
        click(loginBtn);
    }






}
