package com.redzone.ui.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.util.List;

public class GamePage {
    private final WebDriver driver;
    private final WebDriverWait wait;

    private final By addTenGame = By.xpath("//form[.//input[@name='type' and @value='add']]//input[@name='tenGame']");
    private final By addNhaPhatHanh = By.xpath("//form[.//input[@name='type' and @value='add']]//input[@name='nhaPhatHanh']");
    private final By addTheLoai = By.xpath("//form[.//input[@name='type' and @value='add']]//select[@name='theLoai']");
    private final By addTag = By.xpath("//form[.//input[@name='type' and @value='add']]//select[@name='tag']");
    private final By addHinhAnh = By.id("addGameImgInput");
    private final By addSubmitBtn = By.xpath("//form[.//input[@name='type' and @value='add']]//button[@type='submit']");

    private final By editTenGame = By.id("editTenGame");
    private final By editNhaPhatHanh = By.id("editNhaPhatHanh");
    private final By editTheLoai = By.id("editTheLoai");
    private final By editTag = By.id("editTag");
    private final By editSaveBtn = By.cssSelector("#editGameModal button[type='submit']");

    public GamePage(WebDriver driver, WebDriverWait wait) {
        this.driver = driver;
        this.wait = wait;
    }

    public void open(String baseUrl) {
        driver.get(baseUrl + "/admin/games");
        wait.until(ExpectedConditions.visibilityOfElementLocated(addTenGame));
    }

    public void addGame(String name, String publisher, String genre, String tag, String imageUrl) {
        driver.findElement(addTenGame).clear();
        driver.findElement(addTenGame).sendKeys(name);
        driver.findElement(addNhaPhatHanh).clear();
        driver.findElement(addNhaPhatHanh).sendKeys(publisher);
        new Select(driver.findElement(addTheLoai)).selectByValue(genre);
        new Select(driver.findElement(addTag)).selectByValue(tag);
        driver.findElement(addHinhAnh).clear();
        driver.findElement(addHinhAnh).sendKeys(imageUrl);
        driver.findElement(addSubmitBtn).click();
    }

    public boolean hasGame(String name) {
        List<WebElement> rows = driver.findElements(
                By.xpath("//table//tbody/tr[.//button[@data-ten='" + name + "']]")
        );
        return !rows.isEmpty();
    }

    public void updateGame(String oldName, String newName, String newPublisher, String newGenre, String newTag) {
        By editBtn = By.xpath("//table//tbody/tr[.//button[@data-ten='" + oldName + "']]//button[@onclick='openEditGameFromBtn(this)']");
        WebElement btn = wait.until(ExpectedConditions.elementToBeClickable(editBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", btn);
        btn.click();

        wait.until(ExpectedConditions.visibilityOfElementLocated(editTenGame));
        driver.findElement(editTenGame).clear();
        driver.findElement(editTenGame).sendKeys(newName);
        driver.findElement(editNhaPhatHanh).clear();
        driver.findElement(editNhaPhatHanh).sendKeys(newPublisher);
        new Select(driver.findElement(editTheLoai)).selectByValue(newGenre);
        new Select(driver.findElement(editTag)).selectByValue(newTag);
        driver.findElement(editSaveBtn).click();
    }

    public void deleteGame(String name) {
        By deleteLink = By.xpath("//table//tbody/tr[.//button[@data-ten='" + name + "']]//a[contains(@href,'action=delete')]");
        WebElement link = wait.until(ExpectedConditions.elementToBeClickable(deleteLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView({block:'center'});", link);
        link.click();
        wait.until(ExpectedConditions.alertIsPresent()).accept();
    }
}