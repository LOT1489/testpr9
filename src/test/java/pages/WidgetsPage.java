package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class WidgetsPage extends BasePage {

    private final By dateInput = By.id("datePickerMonthYearInput");

    public WidgetsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    @Step("Выбрать дату {date}")
    public void setDate(String date) {
        var el = driver.findElement(dateInput);
        el.clear();
        el.sendKeys(date);
        el.submit();
    }

    @Step("Проверить выбранную дату")
    public boolean isDateSelected(String date) {
        return driver.findElement(dateInput).getAttribute("value").equals(date);
    }
}
