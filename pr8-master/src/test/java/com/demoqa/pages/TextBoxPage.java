package com.demoqa.pages;

import com.demoqa.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class TextBoxPage extends BasePage {
    
    @FindBy(id = "userName")
    private WebElement fullNameField;
    
    @FindBy(id = "userEmail")
    private WebElement emailField;
    
    @FindBy(id = "currentAddress")
    private WebElement currentAddressField;
    
    @FindBy(id = "permanentAddress")
    private WebElement permanentAddressField;
    
    @FindBy(id = "submit")
    private WebElement submitButton;
    
    @FindBy(id = "output")
    private WebElement outputDiv;
    
    @FindBy(css = "#userEmail.field-error")
    private WebElement emailError;
    
    public TextBoxPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    @Step("Navigate to Text Box page")
    public void navigateToTextBox() {
        driver.get("https://demoqa.com/text-box");
    }
    
    @Step("Fill form with name: {name}, email: {email}, current address: {currentAddress}, permanent address: {permanentAddress}")
    public void fillTextBox(String name, String email, String currentAddress, String permanentAddress) {
        waitForElementToBeVisible(fullNameField);
        fullNameField.clear();
        fullNameField.sendKeys(name);
        
        emailField.clear();
        emailField.sendKeys(email);
        
        currentAddressField.clear();
        currentAddressField.sendKeys(currentAddress);
        
        permanentAddressField.clear();
        permanentAddressField.sendKeys(permanentAddress);
    }
    
    @Step("Submit the form")
    public void submitForm() {
        waitForElementToBeClickable(submitButton);
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", submitButton);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        js.executeScript("arguments[0].click();", submitButton);
    }
    
    @Step("Verify output contains name: {name}")
    public boolean verifyOutputContainsName(String name) {
        waitForElementToBeVisible(outputDiv);
        return outputDiv.getText().contains(name);
    }
    
    @Step("Verify output contains email: {email}")
    public boolean verifyOutputContainsEmail(String email) {
        waitForElementToBeVisible(outputDiv);
        return outputDiv.getText().contains(email);
    }
    
    @Step("Check if email field has error")
    public boolean hasEmailError() {
        try {
            return emailError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    @Step("Get output text")
    public String getOutputText() {
        waitForElementToBeVisible(outputDiv);
        return outputDiv.getText();
    }
}
