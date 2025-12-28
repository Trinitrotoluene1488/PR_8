package com.demoqa.pages;

import com.demoqa.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.io.File;
import java.nio.file.Paths;

public class UploadDownloadPage extends BasePage {
    
    @FindBy(id = "uploadFile")
    private WebElement uploadFileInput;
    
    @FindBy(id = "downloadButton")
    private WebElement downloadButton;
    
    @FindBy(id = "uploadedFilePath")
    private WebElement uploadedFilePath;
    
    public UploadDownloadPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    @Step("Navigate to Upload and Download page")
    public void navigateToUploadDownload() {
        driver.get("https://demoqa.com/upload-download");
    }
    
    @Step("Upload file: {fileName}")
    public void uploadFile(String fileName) {
        waitForElementToBeVisible(uploadFileInput);
        String filePath = Paths.get(System.getProperty("user.dir"), "src", "test", "resources", fileName).toString();
        uploadFileInput.sendKeys(filePath);
    }
    
    @Step("Download file")
    public void downloadFile() {
        waitForElementToBeClickable(downloadButton);
        downloadButton.click();
    }
    
    @Step("Get uploaded file path")
    public String getUploadedFilePath() {
        waitForElementToBeVisible(uploadedFilePath);
        return uploadedFilePath.getText();
    }
    
    @Step("Verify file was uploaded successfully")
    public boolean verifyFileUploaded(String fileName) {
        String uploadedPath = getUploadedFilePath();
        return uploadedPath.contains(fileName);
    }
    
    @Step("Check if downloaded file exists")
    public boolean checkDownloadedFileExists(String fileName) {
        String downloadPath = System.getProperty("user.home") + "/Downloads/" + fileName;
        File file = new File(downloadPath);
        return file.exists();
    }
}
