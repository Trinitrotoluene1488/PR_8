package com.demoqa.tests;

import com.demoqa.base.BaseTest;
import com.demoqa.pages.TextBoxPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Elements")
@Feature("Text Box")
@Owner("DemoQA Automation")
public class TextBoxTests extends BaseTest {
    
    @Test
    @Story("Submit form with valid data")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test successful submission of Text Box form with valid data")
    public void testValidTextBoxSubmission() {
        TextBoxPage textBoxPage = new TextBoxPage(driver);
        
        textBoxPage.navigateToTextBox();
        textBoxPage.fillTextBox("John Doe", "john.doe@example.com", "123 Main St, City", "456 Oak Ave, Town");
        textBoxPage.submitForm();
        
        Assert.assertTrue(textBoxPage.verifyOutputContainsName("John Doe"), "Name should be present in output");
        Assert.assertTrue(textBoxPage.verifyOutputContainsEmail("john.doe@example.com"), "Email should be present in output");
    }
    
    @Test
    @Story("Validate invalid email format")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test validation of invalid email format in Text Box form")
    public void testInvalidEmailValidation() {
        TextBoxPage textBoxPage = new TextBoxPage(driver);
        
        textBoxPage.navigateToTextBox();
        textBoxPage.fillTextBox("Jane Smith", "invalid-email", "789 Pine St, Village", "321 Elm St, County");
        textBoxPage.submitForm();
        
        Assert.assertTrue(textBoxPage.hasEmailError(), "Email field should show error for invalid format");
    }
}
