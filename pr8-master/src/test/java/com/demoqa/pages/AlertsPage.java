package com.demoqa.pages;

import com.demoqa.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.Alert;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class AlertsPage extends BasePage {
    
    @FindBy(id = "alertButton")
    private WebElement alertButton;
    
    @FindBy(id = "timerAlertButton")
    private WebElement timerAlertButton;
    
    @FindBy(id = "confirmButton")
    private WebElement confirmButton;
    
    @FindBy(id = "promtButton")
    private WebElement promptButton;
    
    @FindBy(id = "confirmResult")
    private WebElement confirmResult;
    
    @FindBy(id = "promptResult")
    private WebElement promptResult;
    
    public AlertsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    @Step("Navigate to Alerts page")
    public void navigateToAlerts() {
        driver.get("https://demoqa.com/alerts");
    }
    
    @Step("Click alert button")
    public void clickAlertButton() {
        waitForElementToBeClickable(alertButton);
        alertButton.click();
    }
    
    @Step("Click timer alert button")
    public void clickTimerAlertButton() {
        waitForElementToBeClickable(timerAlertButton);
        timerAlertButton.click();
    }
    
    @Step("Click confirm button")
    public void clickConfirmButton() {
        waitForElementToBeClickable(confirmButton);
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", confirmButton);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        js.executeScript("arguments[0].click();", confirmButton);
    }
    
    @Step("Click prompt button")
    public void clickPromptButton() {
        waitForElementToBeClickable(promptButton);
        org.openqa.selenium.JavascriptExecutor js = (org.openqa.selenium.JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView(true);", promptButton);
        try {
            Thread.sleep(500);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        js.executeScript("arguments[0].click();", promptButton);
    }
    
    @Step("Accept alert")
    public void acceptAlert() {
        waitForAlertToBePresent();
        Alert alert = driver.switchTo().alert();
        alert.accept();
    }
    
    @Step("Dismiss alert")
    public void dismissAlert() {
        waitForAlertToBePresent();
        Alert alert = driver.switchTo().alert();
        alert.dismiss();
    }
    
    @Step("Send text to prompt alert: {text}")
    public void sendTextToPrompt(String text) {
        waitForAlertToBePresent();
        Alert alert = driver.switchTo().alert();
        alert.sendKeys(text);
        alert.accept();
    }
    
    @Step("Get alert text")
    public String getAlertText() {
        waitForAlertToBePresent();
        Alert alert = driver.switchTo().alert();
        return alert.getText();
    }
    
    @Step("Get confirm result")
    public String getConfirmResult() {
        waitForElementToBeVisible(confirmResult);
        return confirmResult.getText();
    }
    
    @Step("Get prompt result")
    public String getPromptResult() {
        waitForElementToBeVisible(promptResult);
        return promptResult.getText();
    }
}
