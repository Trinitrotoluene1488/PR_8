package com.demoqa.tests;

import com.demoqa.base.BaseTest;
import com.demoqa.pages.DatePickerPage;
import io.qameta.allure.*;
import org.testng.Assert;
import org.testng.annotations.Test;

@Epic("Widgets")
@Feature("Date Picker")
@Owner("DemoQA Automation")
public class DatePickerTests extends BaseTest {
    
    @Test
    @Story("Select date using dropdown")
    @Severity(SeverityLevel.CRITICAL)
    @Description("Test selecting date using month and year dropdowns")
    public void testSelectDateUsingDropdown() {
        DatePickerPage datePickerPage = new DatePickerPage(driver);
        
        datePickerPage.navigateToDatePicker();
        datePickerPage.clickDatePickerInput();
        datePickerPage.selectMonth("March");
        datePickerPage.selectYear("2024");
        datePickerPage.selectDay("15");
        
        String selectedDate = datePickerPage.getSelectedDate();
        Assert.assertTrue(selectedDate.contains("03/15/2024"), "Selected date should contain March 15, 2024");
    }
    
    @Test
    @Story("Set date using input field")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test setting date using direct input")
    public void testSetDateUsingInput() {
        DatePickerPage datePickerPage = new DatePickerPage(driver);
        
        datePickerPage.navigateToDatePicker();
        datePickerPage.setDateUsingInput("12/25/2023");
        
        String selectedDate = datePickerPage.getSelectedDate();
        Assert.assertEquals(selectedDate, "12/25/2023", "Date should be set correctly via input");
    }
    
    @Test
    @Story("Verify date selection")
    @Severity(SeverityLevel.NORMAL)
    @Description("Test verification of selected date")
    public void testVerifyDateSelection() {
        DatePickerPage datePickerPage = new DatePickerPage(driver);
        
        datePickerPage.navigateToDatePicker();
        datePickerPage.clickDatePickerInput();
        datePickerPage.selectMonth("June");
        datePickerPage.selectYear("2025");
        datePickerPage.selectDay("10");
        
        boolean isDateSelected = datePickerPage.verifyDateSelected("06/10/2025");
        Assert.assertTrue(isDateSelected, "Date should be selected correctly");
    }
}
