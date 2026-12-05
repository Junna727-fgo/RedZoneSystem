package com.redzone.ui.tests;

import com.redzone.ui.base.BaseTest;
import com.redzone.ui.pages.GamePage;
import com.redzone.ui.pages.LoginPage;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.testng.Assert;
import org.testng.annotations.Test;

public class GameCrudTest extends BaseTest {

    private static final String CREATED_GAME = "GTA V AutoTest";
    private static final String UPDATED_GAME = "GTA V AutoTest VIP";
    private static final String SAMPLE_IMG = "https://images.unsplash.com/photo-1542751371-adc38448a05e?w=400&q=80";

    private GamePage loginAdminAndOpenGames() {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.open(BASE_URL);
        loginPage.login(ADMIN_USER, ADMIN_PASS);
        wait.until(ExpectedConditions.urlContains("/admin/dashboard"));

        GamePage gamePage = new GamePage(driver, wait);
        gamePage.open(BASE_URL);
        return gamePage;
    }

    @Test(priority = 1, groups = {"smoke"})
    public void UI_CRUD_001_CreateGame() {
        GamePage page = loginAdminAndOpenGames();
        page.addGame(CREATED_GAME, "Rockstar Games", "RPG", "NEW", SAMPLE_IMG);

        wait.until(d -> page.hasGame(CREATED_GAME));
        Assert.assertTrue(page.hasGame(CREATED_GAME));
    }

    @Test(priority = 2, groups = {"smoke"}, dependsOnMethods = {"UI_CRUD_001_CreateGame"})
    public void UI_CRUD_002_UpdateGame() {
        GamePage page = loginAdminAndOpenGames();
        page.updateGame(CREATED_GAME, UPDATED_GAME, "Rockstar Updated", "FPS", "HOT");

        wait.until(d -> page.hasGame(UPDATED_GAME));
        Assert.assertTrue(page.hasGame(UPDATED_GAME));
    }

    @Test(priority = 3, groups = {"smoke"}, dependsOnMethods = {"UI_CRUD_002_UpdateGame"})
    public void UI_CRUD_003_DeleteGame() {
        GamePage page = loginAdminAndOpenGames();
        page.deleteGame(UPDATED_GAME);

        wait.until(d -> !page.hasGame(UPDATED_GAME));
        Assert.assertFalse(page.hasGame(UPDATED_GAME));
    }

    @Test(priority = 4, groups = {"regression"})
    public void UI_CRUD_004_CreateEmptyNameBlocked() {
        GamePage page = loginAdminAndOpenGames();
        page.addGame("", "Rockstar", "MOBA", "HOT", SAMPLE_IMG);

        Assert.assertTrue(driver.getCurrentUrl().contains("/admin/games"));
    }
}