package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.BrowserWindowsPage;

@Epic("Alerts, Frame & Windows")
@Feature("Browser Windows")
public class BrowserWindowsTest extends BaseTest {

    @Story("Проверка новой вкладки")
    @Owner("Фамилия Имя")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void shouldOpenNewTab() {
        BrowserWindowsPage page = new BrowserWindowsPage(driver, wait);
        Assert.assertTrue(page.openNewTab(), "Содержимое новой вкладки неверное");
    }
}
