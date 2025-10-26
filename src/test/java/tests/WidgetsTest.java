package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.WidgetsPage;

@Epic("Widgets")
@Feature("Date Picker")
public class WidgetsTest extends BaseTest {

    @Story("Выбор даты")
    @Owner("Фамилия Имя")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void shouldPickDate() {
        WidgetsPage page = new WidgetsPage(driver, wait);
        page.setDate("10/26/2025");
        Assert.assertTrue(page.isDateSelected("10/26/2025"), "Дата не выбрана корректно");
    }
}
