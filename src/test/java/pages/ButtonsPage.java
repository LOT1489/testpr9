package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ButtonsPage extends BasePage {

    private final By doubleClickBtn = By.id("doubleClickBtn");
    private final By rightClickBtn = By.id("rightClickBtn");
    private final By clickBtn = By.xpath("//button[text()='Click Me']");

    private final By doubleClickMsg = By.id("doubleClickMessage");
    private final By rightClickMsg = By.id("rightClickMessage");
    private final By clickMsg = By.id("dynamicClickMessage");

    public ButtonsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    @Step("Двойной клик по кнопке")
    public void doubleClick() {
        var actions = new org.openqa.selenium.interactions.Actions(driver);
        actions.doubleClick(driver.findElement(doubleClickBtn)).perform();
    }

    @Step("Правый клик по кнопке")
    public void rightClick() {
        var actions = new org.openqa.selenium.interactions.Actions(driver);
        actions.contextClick(driver.findElement(rightClickBtn)).perform();
    }

    @Step("Обычный клик по кнопке")
    public void click() {
        driver.findElement(clickBtn).click();
    }

    @Step("Проверить сообщение")
    public boolean isDoubleClickMessageDisplayed() {
        return driver.findElement(doubleClickMsg).isDisplayed();
    }

    public boolean isRightClickMessageDisplayed() {
        return driver.findElement(rightClickMsg).isDisplayed();
    }

    public boolean isClickMessageDisplayed() {
        return driver.findElement(clickMsg).isDisplayed();
    }
}
