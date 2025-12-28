package com.demoqa.utils;

import io.qameta.allure.Allure;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;

import java.io.ByteArrayInputStream;

public final class Attachments {
    
    private Attachments() {}
    
    public static void attachScreenshot(WebDriver driver, String name) {
        byte[] bytes = ((TakesScreenshot) driver).getScreenshotAs(OutputType.BYTES);
        Allure.addAttachment(name, new ByteArrayInputStream(bytes));
    }
    
    public static void attachText(String name, String content) {
        Allure.addAttachment(name, "text/plain", content, "txt");
    }
}
