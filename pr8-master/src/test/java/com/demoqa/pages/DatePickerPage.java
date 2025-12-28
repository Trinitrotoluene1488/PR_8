package com.demoqa.pages;

import com.demoqa.base.BasePage;
import io.qameta.allure.Step;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class DatePickerPage extends BasePage {
    
    @FindBy(id = "datePickerMonthYearInput")
    private WebElement datePickerInput;
    
    @FindBy(css = ".react-datepicker__month-select")
    private WebElement monthSelect;
    
    @FindBy(css = ".react-datepicker__year-select")
    private WebElement yearSelect;
    
    @FindBy(css = ".react-datepicker__day--selected")
    private WebElement selectedDay;
    
    @FindBy(css = ".react-datepicker__day")
    private WebElement dayElement;
    
    public DatePickerPage(WebDriver driver) {
        super(driver);
        PageFactory.initElements(driver, this);
    }
    
    @Step("Navigate to Date Picker page")
    public void navigateToDatePicker() {
        driver.get("https://demoqa.com/date-picker");
    }
    
    @Step("Click on date picker input")
    public void clickDatePickerInput() {
        waitForElementToBeClickable(datePickerInput);
        datePickerInput.click();
    }
    
    @Step("Select month: {month}")
    public void selectMonth(String month) {
        waitForElementToBeVisible(monthSelect);
        Select monthDropdown = new Select(monthSelect);
        monthDropdown.selectByVisibleText(month);
    }
    
    @Step("Select year: {year}")
    public void selectYear(String year) {
        waitForElementToBeVisible(yearSelect);
        Select yearDropdown = new Select(yearSelect);
        yearDropdown.selectByVisibleText(year);
    }
    
    @Step("Select day: {day}")
    public void selectDay(String day) {
        String dayXPath = "//div[contains(@class, 'react-datepicker__day') and text()='" + day + "' and not(contains(@class, 'react-datepicker__day--outside-month'))]";
        WebElement dayElement = driver.findElement(org.openqa.selenium.By.xpath(dayXPath));
        waitForElementToBeClickable(dayElement);
        dayElement.click();
    }
    
    @Step("Get selected date")
    public String getSelectedDate() {
        waitForElementToBeVisible(datePickerInput);
        return datePickerInput.getAttribute("value");
    }
    
    @Step("Verify date is selected: {expectedDate}")
    public boolean verifyDateSelected(String expectedDate) {
        String actualDate = getSelectedDate();
        return actualDate.equals(expectedDate);
    }
    
    @Step("Set date using input field: {date}")
    public void setDateUsingInput(String date) {
        waitForElementToBeClickable(datePickerInput);
        datePickerInput.click();
        datePickerInput.sendKeys(org.openqa.selenium.Keys.CONTROL + "a");
        datePickerInput.sendKeys(date);
    }
}
