package com.redzone.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class RegisterPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By fullNameInput = By.name("fullName");
    private final By usernameInput = By.name("username");
    private final By passwordInput = By.name("password");
    private final By submitBtn = By.cssSelector("form button[type='submit']");

    public RegisterPage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void open(String baseUrl) {
        driver.get(baseUrl + "/register.jsp");
        wait.until(ExpectedConditions.visibilityOfElementLocated(fullNameInput));
    }

    public void register(String fullName, String username, String password) {
        typeField(fullNameInput, fullName);
        typeField(usernameInput, username);
        typeField(passwordInput, password);
        driver.findElement(submitBtn).click();
    }

    private void typeField(By locator, String value) {
        WebElement el = wait.until(ExpectedConditions.elementToBeClickable(locator));
        el.click();
        ((JavascriptExecutor) driver).executeScript("arguments[0].removeAttribute('readonly');", el);
        el.clear();
        el.sendKeys(value);
    }
}