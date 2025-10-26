package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ButtonsPage;

@Epic("Elements")
@Feature("Buttons")
public class ButtonsTest extends BaseTest {

    @Story("Проверка всех типов кликов")
    @Owner("Фамилия Имя")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void shouldPerformAllClicks() {
        ButtonsPage page = new ButtonsPage(driver, wait);
        page.doubleClick();
        page.rightClick();
        page.click();

        Assert.assertTrue(page.isDoubleClickMessageDisplayed(), "Double click message не отображается");
        Assert.assertTrue(page.isRightClickMessageDisplayed(), "Right click message не отображается");
        Assert.assertTrue(page.isClickMessageDisplayed(), "Click message не отображается");
    }
}
