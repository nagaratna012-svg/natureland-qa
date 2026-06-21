package org.example.pages;

import org.example.utils.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By emailField = By.xpath(
            "//input[@placeholder='Enter Email']");
    private By passwordField = By.xpath(
            "//input[@placeholder='Enter Password']");
    private By loginButton = By.xpath(
            "//button[normalize-space()='Login']");

    public LoginPage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(20));
    }

    public void navigateTo(String url) {
        driver.get(url);
    }

    public void login(String email, String password)
            throws InterruptedException {
        wait.until(ExpectedConditions
                        .visibilityOfElementLocated(emailField))
                .sendKeys(email);
        wait.until(ExpectedConditions
                        .visibilityOfElementLocated(passwordField))
                .sendKeys(password);
        System.out.println("=================================");
        System.out.println("PLEASE SOLVE THE CAPTCHA NOW!");
        System.out.println("You have 20 seconds...");
        System.out.println("=================================");
        Thread.sleep(20000);
        driver.findElement(loginButton).click();
    }
}