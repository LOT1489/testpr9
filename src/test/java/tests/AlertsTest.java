package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.AlertsPage;

@Epic("Alerts, Frame & Windows")
@Feature("Alerts")
public class AlertsTest extends BaseTest {

    @Story("Проверка алертов")
    @Owner("Lname Fname")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void shouldHandleAlerts() {
        AlertsPage page = new AlertsPage(driver, wait);
        page.acceptAlert();
        page.dismissConfirm();
        page.sendPrompt("Test Prompt");

        Assert.assertTrue(page.isPromptResultDisplayed("Test Prompt"), "Prompt результат неверный");
        Assert.assertTrue(page.isConfirmResultDisplayed("Cancel"), "Confirm результат неверный");
    }
}
