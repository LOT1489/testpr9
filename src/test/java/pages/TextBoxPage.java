package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class TextBoxPage extends BasePage {

    private final By fullName = By.id("userName");
    private final By email = By.id("userEmail");
    private final By currentAddress = By.id("currentAddress");
    private final By permanentAddress = By.id("permanentAddress");
    private final By submitBtn = By.id("submit");
    private final By result = By.id("output");

    public TextBoxPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    @Step("Заполнить форму: name={name}, email={emailVal}, curr={curr}, perm={perm}")
    public void fillTextBox(String name, String emailVal, String curr, String perm) {
        driver.findElement(fullName).sendKeys(name);
        driver.findElement(email).sendKeys(emailVal);
        driver.findElement(currentAddress).sendKeys(curr);
        driver.findElement(permanentAddress).sendKeys(perm);
    }

    @Step("Нажать Submit")
    public void submit() {
        driver.findElement(submitBtn).click();
    }

    @Step("Проверить результат формы")
    public boolean isResultDisplayed() {
        return driver.findElement(result).isDisplayed();
    }
}
