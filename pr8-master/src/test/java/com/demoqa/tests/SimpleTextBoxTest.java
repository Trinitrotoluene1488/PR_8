package com.demoqa.tests;

import com.demoqa.base.BaseTest;
import com.demoqa.pages.TextBoxPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Elements")
@Feature("Text Box")
@Owner("DemoQA Automation")
public class SimpleTextBoxTest extends BaseTest {
    
    @Test
    @Story("Simple text box test")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Simple test to verify text box functionality")
    public void testSimpleTextBox() {
        TextBoxPage textBoxPage = new TextBoxPage(driver);
        
        textBoxPage.navigateToTextBox();
        textBoxPage.fillTextBox("Test User", "test@example.com", "Test Address", "Test Permanent Address");
        textBoxPage.submitForm();
        
        Assert.assertTrue(textBoxPage.verifyOutputContainsName("Test User"), "Name should be present in output");
    }
}
