package pages;

import io.qameta.allure.Step;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.WebDriverWait;

public class UploadDownloadPage extends BasePage {

    private final By uploadInput = By.id("uploadFile");
    private final By uploadedFile = By.id("uploadedFilePath");

    public UploadDownloadPage(WebDriver driver, WebDriverWait wait) {
        super(driver, wait);
    }

    @Step("Загрузить файл {filePath}")
    public void uploadFile(String filePath) {
        driver.findElement(uploadInput).sendKeys(filePath);
    }

    @Step("Проверить имя загруженного файла")
    public boolean isFileUploaded(String fileName) {
        return driver.findElement(uploadedFile).getText().contains(fileName);
    }
}
