package com.demoqa.pages;

import com.demoqa.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import java.util.Set;

public class BrowserWindowsPage extends BasePage {
    
    @FindBy(id = "tabButton")
    private WebElement newTabButton;
    
    @FindBy(id = "windowButton")
    private WebElement newWindowButton;
    
    @FindBy(id = "messageWindowButton")
    private WebElement newMessageWindowButton;
    
    @FindBy(id = "sampleHeading")
    private WebElement sampleHeading;
    
    public BrowserWindowsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    @Step("Navigate to Browser Windows page")
    public void navigateToBrowserWindows() {
        driver.get("https://demoqa.com/browser-windows");
    }
    
    @Step("Click new tab button")
    public void clickNewTabButton() {
        waitForElementToBeClickable(newTabButton);
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", newTabButton);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        js.executeScript("arguments[0].click();", newTabButton);
    }
    
    @Step("Click new window button")
    public void clickNewWindowButton() {
        waitForElementToBeClickable(newWindowButton);
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", newWindowButton);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        js.executeScript("arguments[0].click();", newWindowButton);
    }
    
    @Step("Click new message window button")
    public void clickNewMessageWindowButton() {
        waitForElementToBeClickable(newMessageWindowButton);
        newMessageWindowButton.click();
    }
    
    @Step("Switch to new tab")
    public void switchToNewTab() {
        String originalWindow = driver.getWindowHandle();
        Set<String> allWindows = driver.getWindowHandles();
        
        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(originalWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
    }
    
    @Step("Close current tab and switch to original")
    public void closeCurrentTabAndSwitchToOriginal() {
        String currentWindow = driver.getWindowHandle();
        driver.close();
        
        Set<String> allWindows = driver.getWindowHandles();
        for (String windowHandle : allWindows) {
            if (!windowHandle.equals(currentWindow)) {
                driver.switchTo().window(windowHandle);
                break;
            }
        }
    }
    
    @Step("Get sample heading text")
    public String getSampleHeadingText() {
        waitForElementToBeVisible(sampleHeading);
        return sampleHeading.getText();
    }
    
    @Step("Verify new tab content")
    public boolean verifyNewTabContent() {
        try {
            waitForElementToBeVisible(sampleHeading);
            return sampleHeading.getText().contains("This is a sample page");
        } catch (Exception e) {
            return false;
        }
    }
    
    @Step("Get current window handle")
    public String getCurrentWindowHandle() {
        return driver.getWindowHandle();
    }
    
    @Step("Get all window handles")
    public Set<String> getAllWindowHandles() {
        return driver.getWindowHandles();
    }
}
