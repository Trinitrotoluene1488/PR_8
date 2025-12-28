package com.demoqa.pages;

import com.demoqa.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ButtonsPage extends BasePage {
    
    @FindBy(id = "doubleClickBtn")
    private WebElement doubleClickButton;
    
    @FindBy(id = "rightClickBtn")
    private WebElement rightClickButton;
    
    @FindBy(xpath = "//button[text()='Click Me']")
    private WebElement clickMeButton;
    
    @FindBy(id = "doubleClickMessage")
    private WebElement doubleClickMessage;
    
    @FindBy(id = "rightClickMessage")
    private WebElement rightClickMessage;
    
    @FindBy(id = "dynamicClickMessage")
    private WebElement dynamicClickMessage;
    
    public ButtonsPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    @Step("Navigate to Buttons page")
    public void navigateToButtons() {
        driver.get("https://demoqa.com/buttons");
    }
    
    @Step("Perform double click on button")
    public void performDoubleClick() {
        waitForElementToBeVisible(doubleClickButton);
        Actions actions = new Actions(driver);
        actions.doubleClick(doubleClickButton).perform();
    }
    
    @Step("Perform right click on button")
    public void performRightClick() {
        waitForElementToBeVisible(rightClickButton);
        Actions actions = new Actions(driver);
        actions.contextClick(rightClickButton).perform();
    }
    
    @Step("Perform single click on button")
    public void performSingleClick() {
        waitForElementToBeClickable(clickMeButton);
        clickMeButton.click();
    }
    
    @Step("Verify double click message")
    public String getDoubleClickMessage() {
        waitForElementToBeVisible(doubleClickMessage);
        return doubleClickMessage.getText();
    }
    
    @Step("Verify right click message")
    public String getRightClickMessage() {
        waitForElementToBeVisible(rightClickMessage);
        return rightClickMessage.getText();
    }
    
    @Step("Verify dynamic click message")
    public String getDynamicClickMessage() {
        waitForElementToBeVisible(dynamicClickMessage);
        return dynamicClickMessage.getText();
    }
}
