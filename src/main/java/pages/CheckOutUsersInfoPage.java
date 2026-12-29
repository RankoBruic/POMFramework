package pages;

import org.openqa.selenium.By;
import com.github.javafaker.Faker;
import org.openqa.selenium.WebDriver;

import java.time.Duration;

public class CheckOutUsersInfoPage extends BasePage {

    private By firstNameInputField = By.id("first-name");

    private By lastNameInputField = By.id("last-name");

    private By zipCodeInputField = By.id("postal-code");

    private By continueButton = By.id("continue");

    Faker faker = new Faker();

    public CheckOutUsersInfoPage(WebDriver driver, Duration timeout) {
        super(driver, timeout);
    }

    public void fillUsersInfoAndContinue(){
        type(firstNameInputField, faker.name().firstName());
        type(lastNameInputField, faker.name().lastName());
        type(zipCodeInputField, "11080");
        click(continueButton);
    }

}
