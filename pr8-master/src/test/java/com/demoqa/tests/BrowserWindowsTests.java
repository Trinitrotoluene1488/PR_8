package com.demoqa.tests;

import com.demoqa.base.BaseTest;
import com.demoqa.pages.BrowserWindowsPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Alerts, Frame & Windows")
@Feature("Browser Windows")
@Owner("DemoQA Automation")
public class BrowserWindowsTests extends BaseTest {
    
    @Test
    @Story("New tab functionality")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test opening new tab, switching context, verifying content, and closing")
    public void testNewTabFunctionality() {
        BrowserWindowsPage browserWindowsPage = new BrowserWindowsPage(driver);
        
        browserWindowsPage.navigateToBrowserWindows();
        String originalWindow = browserWindowsPage.getCurrentWindowHandle();
        
        browserWindowsPage.clickNewTabButton();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        browserWindowsPage.switchToNewTab();
        
        Assert.assertTrue(browserWindowsPage.verifyNewTabContent(), "New tab should contain sample content");
        
        String sampleHeading = browserWindowsPage.getSampleHeadingText();
        Assert.assertEquals(sampleHeading, "This is a sample page", "Sample heading should be correct");
        
        browserWindowsPage.closeCurrentTabAndSwitchToOriginal();
        
        String currentWindow = browserWindowsPage.getCurrentWindowHandle();
        Assert.assertEquals(currentWindow, originalWindow, "Should be back to original window");
    }
    
    @Test
    @Story("New window functionality")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test opening new window and switching context")
    public void testNewWindowFunctionality() {
        BrowserWindowsPage browserWindowsPage = new BrowserWindowsPage(driver);
        
        browserWindowsPage.navigateToBrowserWindows();
        String originalWindow = browserWindowsPage.getCurrentWindowHandle();
        
        browserWindowsPage.clickNewWindowButton();
        
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        browserWindowsPage.switchToNewTab();
        
        Assert.assertTrue(browserWindowsPage.verifyNewTabContent(), "New window should contain sample content");
        
        browserWindowsPage.closeCurrentTabAndSwitchToOriginal();
        
        String currentWindow = browserWindowsPage.getCurrentWindowHandle();
        Assert.assertEquals(currentWindow, originalWindow, "Should be back to original window");
    }
}
