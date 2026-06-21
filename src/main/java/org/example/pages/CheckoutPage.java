package org.example.pages;

import org.example.utils.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public class CheckoutPage {
    private WebDriver driver;
    private WebDriverWait wait;

    private By checkInBtn = By.xpath(
            "//button[normalize-space()='Check-in']");
    private By checkOutBtn = By.xpath(
            "//button[normalize-space()='Check-out']");
    private By goToPaymentsBtn = By.xpath(
            "//button[normalize-space()='Go to Payments']");
    private By cashBtn = By.xpath(
            "//button[normalize-space()='CASH']");
    private By visaBtn = By.xpath(
            "//button[normalize-space()='VISA']");
    private By amountField = By.xpath(
            "//input[@type='number' or " +
                    "contains(@class,'amount')]");
    private By confirmBtn = By.xpath(
            "//button[normalize-space()='Confirm']");
    private By saleClosedMsg = By.xpath(
            "//*[contains(text(),'Closed') or " +
                    "contains(text(),'Sale #')]");

    public CheckoutPage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(20));
    }

    public void clickCheckIn() {
        wait.until(ExpectedConditions
                .elementToBeClickable(checkInBtn)).click();
        System.out.println("Checked in!");
    }

    public void clickCheckOut() {
        wait.until(ExpectedConditions
                .elementToBeClickable(checkOutBtn)).click();
        System.out.println("Checked out!");
    }

    public void goToPayments() {
        wait.until(ExpectedConditions
                .elementToBeClickable(goToPaymentsBtn)).click();
        System.out.println("Going to payments!");
    }

    public void makePartialCashPayment(String amount)
            throws InterruptedException {
        wait.until(ExpectedConditions
                .elementToBeClickable(cashBtn)).click();
        Thread.sleep(1000);
        WebElement field = wait.until(ExpectedConditions
                .visibilityOfElementLocated(amountField));
        field.clear();
        field.sendKeys(amount);
        wait.until(ExpectedConditions
                .elementToBeClickable(confirmBtn)).click();
        System.out.println("Cash payment done: " + amount);
    }

    public void makeRemainingPaymentViaVisa(String amount)
            throws InterruptedException {
        wait.until(ExpectedConditions
                .elementToBeClickable(visaBtn)).click();
        Thread.sleep(1000);
        WebElement field = wait.until(ExpectedConditions
                .visibilityOfElementLocated(amountField));
        field.clear();
        field.sendKeys(amount);
        wait.until(ExpectedConditions
                .elementToBeClickable(confirmBtn)).click();
        System.out.println("Visa payment done: " + amount);
    }

    public boolean isPaymentCompleted() {
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(saleClosedMsg))
                .isDisplayed();
    }
}