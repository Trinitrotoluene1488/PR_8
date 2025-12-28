package com.demoqa.tests;

import com.demoqa.base.BaseTest;
import com.demoqa.pages.AlertsPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Alerts, Frame & Windows")
@Feature("Alerts")
@Owner("DemoQA Automation")
public class AlertsTests extends BaseTest {
    
    @Test
    @Story("Accept alert")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test accepting alert dialog")
    public void testAcceptAlert() {
        AlertsPage alertsPage = new AlertsPage(driver);
        
        alertsPage.navigateToAlerts();
        alertsPage.clickAlertButton();
        
        String alertText = alertsPage.getAlertText();
        Assert.assertEquals(alertText, "You clicked a button", "Alert text should be correct");
        
        alertsPage.acceptAlert();
    }
    
    @Test
    @Story("Dismiss alert")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test dismissing alert dialog")
    public void testDismissAlert() {
        AlertsPage alertsPage = new AlertsPage(driver);
        
        alertsPage.navigateToAlerts();
        alertsPage.clickConfirmButton();
        
        try {
            Thread.sleep(1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String alertText = alertsPage.getAlertText();
        Assert.assertEquals(alertText, "Do you confirm action?", "Confirm alert text should be correct");
        
        alertsPage.dismissAlert();
        
        String result = alertsPage.getConfirmResult();
        Assert.assertEquals(result, "You selected Cancel", "Dismiss result should be correct");
    }
    
    @Test
    @Story("Prompt alert handling")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test prompt alert with text input")
    public void testPromptAlert() {
        AlertsPage alertsPage = new AlertsPage(driver);
        
        alertsPage.navigateToAlerts();
        alertsPage.clickPromptButton();
        
        String alertText = alertsPage.getAlertText();
        Assert.assertEquals(alertText, "Please enter your name", "Prompt alert text should be correct");
        
        alertsPage.sendTextToPrompt("Test User");
        
        String result = alertsPage.getPromptResult();
        Assert.assertEquals(result, "You entered Test User", "Prompt result should be correct");
    }
    
    @Test
    @Story("Timer alert")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test timer alert that appears after 5 seconds")
    public void testTimerAlert() {
        AlertsPage alertsPage = new AlertsPage(driver);
        
        alertsPage.navigateToAlerts();
        alertsPage.clickTimerAlertButton();
        
        try {
            Thread.sleep(6000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        String alertText = alertsPage.getAlertText();
        Assert.assertEquals(alertText, "This alert appeared after 5 seconds", "Timer alert text should be correct");
        
        alertsPage.acceptAlert();
    }
}
