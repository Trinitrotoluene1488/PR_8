package com.demoqa.tests;

import com.demoqa.base.BaseTest;
import com.demoqa.pages.UploadDownloadPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;

@Epic("Elements")
@Feature("Upload and Download")
@Owner("DemoQA Automation")
public class UploadDownloadTests extends BaseTest {
    
    @Test
    @Story("File upload verification")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test file upload functionality and path confirmation")
    public void testFileUpload() throws IOException {
        UploadDownloadPage uploadDownloadPage = new UploadDownloadPage(driver);
        
        String testFileName = "test-file.txt";
        String testContent = "This is a test file for upload";
        
        String testFilePath = Paths.get(System.getProperty("user.dir"), "src", "test", "resources", testFileName).toString();
        Files.write(Paths.get(testFilePath), testContent.getBytes());
        
        uploadDownloadPage.navigateToUploadDownload();
        uploadDownloadPage.uploadFile(testFileName);
        
        Assert.assertTrue(uploadDownloadPage.verifyFileUploaded(testFileName), "File should be uploaded successfully");
        
        Files.deleteIfExists(Paths.get(testFilePath));
    }
    
    @Test
    @Story("File download verification")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test file download functionality")
    public void testFileDownload() {
        UploadDownloadPage uploadDownloadPage = new UploadDownloadPage(driver);
        
        uploadDownloadPage.navigateToUploadDownload();
        uploadDownloadPage.downloadFile();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String downloadPath = System.getProperty("user.home") + "/Downloads/sampleFile.jpeg";
        File downloadedFile = new File(downloadPath);
        
        Assert.assertTrue(downloadedFile.exists(), "Downloaded file should exist");
        
        if (downloadedFile.exists()) {
            downloadedFile.delete();
        }
    }
}
