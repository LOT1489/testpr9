package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertsPage extends BasePage {

    private final By alertBtn = By.id("alertButton");
    private final By timerAlertBtn = By.id("timerAlertButton");
    private final By confirmBtn = By.id("confirmButton");
    private final By promptBtn = By.id("promtButton");

    private final By confirmResult = By.id("confirmResult");
    private final By promptResult = By.id("promptResult");

    public AlertsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    @Step("Открыть алерт и принять")
    public void acceptAlert() {
        driver.findElement(alertBtn).click();
        Alert alert = wait.until(d -> d.switchTo().alert());
        alert.accept();
    }

    @Step("Открыть confirm и выбрать Dismiss")
    public void dismissConfirm() {
        driver.findElement(confirmBtn).click();
        Alert alert = wait.until(d -> d.switchTo().alert());
        alert.dismiss();
    }

    @Step("Открыть prompt и ввести текст {text}")
    public void sendPrompt(String text) {
        driver.findElement(promptBtn).click();
        Alert alert = wait.until(d -> d.switchTo().alert());
        alert.sendKeys(text);
        alert.accept();
    }

    @Step("Проверить результат prompt")
    public boolean isPromptResultDisplayed(String text) {
        return driver.findElement(promptResult).getText().contains(text);
    }

    @Step("Проверить результат confirm")
    public boolean isConfirmResultDisplayed(String text) {
        return driver.findElement(confirmResult).getText().contains(text);
    }
}
