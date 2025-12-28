package com.demoqa.tests;

import com.demoqa.base.BaseTest;
import com.demoqa.pages.ButtonsPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Elements")
@Feature("Buttons")
@Owner("DemoQA Automation")
public class ButtonsTests extends BaseTest {
    
    @Test
    @Story("Double click button verification")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test double click functionality and message verification")
    public void testDoubleClickButton() {
        ButtonsPage buttonsPage = new ButtonsPage(driver);
        
        buttonsPage.navigateToButtons();
        buttonsPage.performDoubleClick();
        
        String message = buttonsPage.getDoubleClickMessage();
        Assert.assertEquals(message, "You have done a double click", "Double click message should be correct");
    }
    
    @Test
    @Story("Right click button verification")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test right click functionality and message verification")
    public void testRightClickButton() {
        ButtonsPage buttonsPage = new ButtonsPage(driver);
        
        buttonsPage.navigateToButtons();
        buttonsPage.performRightClick();
        
        String message = buttonsPage.getRightClickMessage();
        Assert.assertEquals(message, "You have done a right click", "Right click message should be correct");
    }
    
    @Test
    @Story("Single click button verification")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test single click functionality and message verification")
    public void testSingleClickButton() {
        ButtonsPage buttonsPage = new ButtonsPage(driver);
        
        buttonsPage.navigateToButtons();
        buttonsPage.performSingleClick();
        
        String message = buttonsPage.getDynamicClickMessage();
        Assert.assertEquals(message, "You have done a dynamic click", "Dynamic click message should be correct");
    }
}
