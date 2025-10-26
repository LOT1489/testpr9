package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.Set;

public class BrowserWindowsPage extends BasePage {

    private final By newTabBtn = By.id("tabButton");
    private final By newWindowBtn = By.id("windowButton");

    public BrowserWindowsPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    @Step("Открыть новую вкладку и проверить содержимое")
    public boolean openNewTab() {
        String original = driver.getWindowHandle();
        driver.findElement(newTabBtn).click();
        Set<String> handles = driver.getWindowHandles();
        handles.remove(original);
        driver.switchTo().window(handles.iterator().next());
        boolean result = driver.getPageSource().contains("This is a sample page");
        driver.close();
        driver.switchTo().window(original);
        return result;
    }
}
