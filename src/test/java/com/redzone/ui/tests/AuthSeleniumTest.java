package com.redzone.ui.tests;

import com.redzone.ui.base.BaseTest;
import com.redzone.ui.pages.LoginPage;
import com.redzone.ui.pages.RegisterPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class AuthSeleniumTest extends BaseTest {

    @Test(groups = {"smoke"})
    public void UI_LOG_001_LoginAdminSuccess() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        loginPage.login(ADMIN_USER, ADMIN_PASS);

        wait.until(ExpectedConditions.urlContains("/admin/dashboard"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/admin/dashboard"));
    }

    @Test(groups = {"smoke"})
    public void UI_LOG_002_LoginMemberSuccess() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        loginPage.login(MEMBER_USER, MEMBER_PASS);

        wait.until(ExpectedConditions.urlContains("/profile"));
        Assert.assertTrue(driver.getCurrentUrl().contains("/profile"));
    }

    @Test(groups = {"regression"})
    public void UI_LOG_003_LoginWrongPassword() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        loginPage.login(ADMIN_USER, "wrong_pass_999");

        Assert.assertFalse(driver.getCurrentUrl().contains("/admin/dashboard"));
    }

    @Test(groups = {"regression"})
    public void UI_LOG_004_LogoutBlocksAdminAccess() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        loginPage.login(ADMIN_USER, ADMIN_PASS);
        wait.until(ExpectedConditions.urlContains("/admin/dashboard"));

        driver.get(BASE_URL + "/logout");
        wait.until(ExpectedConditions.urlContains("/index.jsp"));

        driver.get(BASE_URL + "/admin/dashboard");
        wait.until(ExpectedConditions.urlContains("error=login_required"));
        Assert.assertTrue(driver.getCurrentUrl().contains("error=login_required"));
    }

    @Test(groups = {"smoke"})
    public void UI_REG_001_RegisterNewMemberSuccess() {
        RegisterPage registerPage = new RegisterPage(driver, wait);
        registerPage.open(BASE_URL);
        String uniqueUser = "auto_" + System.currentTimeMillis();
        registerPage.register("Auto Test User", uniqueUser, "Test@123");

        wait.until(ExpectedConditions.urlContains("success=registered"));
        Assert.assertTrue(driver.getCurrentUrl().contains("success=registered"));
    }

    @Test(groups = {"regression"})
    public void UI_REG_002_RegisterEmptyFieldsBlocked() {
        RegisterPage registerPage = new RegisterPage(driver, wait);
        registerPage.open(BASE_URL);
        registerPage.register("", "", "");

        Assert.assertTrue(driver.getCurrentUrl().contains("/register.jsp"));
    }

    @Test(groups = {"regression"})
    public void UI_REG_003_RegisterDuplicateUsernameFails() {
        RegisterPage registerPage = new RegisterPage(driver, wait);
        registerPage.open(BASE_URL);
        registerPage.register("Duplicate User", ADMIN_USER, "123456");

        wait.until(ExpectedConditions.urlContains("error=failed"));
        Assert.assertTrue(driver.getCurrentUrl().contains("error=failed"));
    }
}