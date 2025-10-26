package tests;

import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.UploadDownloadPage;

@Epic("Elements")
@Feature("Upload and Download")
public class UploadDownloadTest extends BaseTest {

    @Story("Позитив: загрузка файла")
    @Owner("Фамилия Имя")
    @Severity(SeverityLevel.CRITICAL)
    @Test
    public void shouldUploadFile() {
        UploadDownloadPage page = new UploadDownloadPage(driver, wait);
        String path = System.getProperty("user.dir") + "/src/test/resources/testfile.txt";
        page.uploadFile(path);
        Assert.assertTrue(page.isFileUploaded("testfile.txt"), "Файл не загружен");
    }
}
