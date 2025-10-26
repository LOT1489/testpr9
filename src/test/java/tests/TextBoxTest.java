package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.TextBoxPage;

@Epic("Elements")
@Feature("Text Box")
public class TextBoxTest extends BaseTest {

    @Story("Позитивный сценарий")
    @Owner("Фамилия Имя")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void shouldSubmitValidData() {
        TextBoxPage page = new TextBoxPage(driver, wait);
        page.fillTextBox("Ivan Ivanov", "ivan@mail.com", "Addr1", "Addr2");
        page.submit();
        Assert.assertTrue(page.isResultDisplayed(), "Результат не отображается");
    }

    @Story("Негативный сценарий")
    @Owner("Фамилия Имя")
    @Severity(SeverityLevel.NORMAL)
    @Test
    public void shouldShowEmailError() {
        TextBoxPage page = new TextBoxPage(driver, wait);
        page.fillTextBox("Ivan Ivanov", "invalid_email", "Addr1", "Addr2");
        page.submit();
        Assert.assertFalse(page.isResultDisplayed(), "Результат отобразился с некорректным email");
    }
}
