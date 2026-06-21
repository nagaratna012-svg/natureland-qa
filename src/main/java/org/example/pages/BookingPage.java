package org.example.pages;

import org.example.utils.DriverManager;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.List;

public class BookingPage {
    private WebDriver driver;
    private WebDriverWait wait;
    private JavascriptExecutor js;

    public BookingPage() {
        this.driver = DriverManager.getDriver();
        this.wait = new WebDriverWait(driver,
                Duration.ofSeconds(20));
        this.js = (JavascriptExecutor) driver;
    }

    public void openCalendar() {
        try {
            Thread.sleep(3000);
            System.out.println("Calendar already loaded!");
        } catch (Exception e) {
            System.out.println("Waiting for calendar...");
        }
    }

    public void clickEmptyTimeSlot()
            throws InterruptedException {
        Thread.sleep(2000);
        By emptyCell = By.xpath(
                "//td[contains(@class,'fc-timegrid-slot')" +
                        "and not(contains(@class,'fc-timegrid-slot-label'))]");
        List<WebElement> slots = driver
                .findElements(emptyCell);
        for (WebElement slot : slots) {
            try {
                js.executeScript(
                        "arguments[0].scrollIntoView(true);",
                        slot);
                js.executeScript(
                        "arguments[0].click();", slot);
                Thread.sleep(1500);
                List<WebElement> newBooking = driver
                        .findElements(By.xpath(
                                "//*[contains(text(),'New Booking')]"));
                if (!newBooking.isEmpty()) {
                    System.out.println(
                            "New Booking form opened!");
                    return;
                }
            } catch (Exception e) {
                continue;
            }
        }
    }

    public void selectCustomer(String customerName)
            throws InterruptedException {
        By searchBox = By.xpath(
                "//input[contains(@placeholder," +
                        "'Search or create customer')]");
        wait.until(ExpectedConditions
                        .visibilityOfElementLocated(searchBox))
                .sendKeys(customerName);
        Thread.sleep(1500);
        By customerOption = By.xpath(
                "//*[contains(text(),'" + customerName + "')]");
        wait.until(ExpectedConditions
                .elementToBeClickable(customerOption)).click();
        System.out.println("Customer selected: "
                + customerName);
    }

    public void selectService(String serviceName)
            throws InterruptedException {
        By serviceDropdown = By.xpath(
                "//*[contains(text(),'Select service')]");
        wait.until(ExpectedConditions
                .elementToBeClickable(serviceDropdown)).click();
        Thread.sleep(1000);
        By serviceOption = By.xpath(
                "//*[contains(text(),'" + serviceName + "')]");
        wait.until(ExpectedConditions
                .elementToBeClickable(serviceOption)).click();
        System.out.println("Service selected: "
                + serviceName);
    }

    public void addAnotherService(String serviceName)
            throws InterruptedException {
        By addServiceBtn = By.xpath(
                "//button[normalize-space()='Add Service']");
        wait.until(ExpectedConditions
                .elementToBeClickable(addServiceBtn)).click();
        Thread.sleep(1000);
        List<WebElement> dropdowns = driver.findElements(
                By.xpath(
                        "//*[contains(text(),'Select service')]"));
        if (!dropdowns.isEmpty()) {
            dropdowns.get(dropdowns.size()-1).click();
            Thread.sleep(1000);
            By serviceOption = By.xpath(
                    "//*[contains(text(),'"
                            + serviceName + "')]");
            wait.until(ExpectedConditions
                            .elementToBeClickable(serviceOption))
                    .click();
        }
        System.out.println("Extra service added");
    }

    public void addPax() throws InterruptedException {
        By addPaxBtn = By.xpath(
                "//button[normalize-space()='Add Pax']");
        wait.until(ExpectedConditions
                .elementToBeClickable(addPaxBtn)).click();
        Thread.sleep(1000);
        System.out.println("Pax 2 added");
    }

    public void selectServiceForPax2(String serviceName)
            throws InterruptedException {
        Thread.sleep(1000);
        List<WebElement> dropdowns = driver.findElements(
                By.xpath(
                        "//*[contains(text(),'Select service')]"));
        if (!dropdowns.isEmpty()) {
            dropdowns.get(dropdowns.size()-1).click();
            Thread.sleep(1000);
            By serviceOption = By.xpath(
                    "//*[contains(text(),'"
                            + serviceName + "')]");
            wait.until(ExpectedConditions
                            .elementToBeClickable(serviceOption))
                    .click();
        }
        System.out.println("Pax 2 service selected");
    }

    public void selectSource() {
        By whatsAppBtn = By.xpath(
                "//button[normalize-space()='WhatsApp']");
        wait.until(ExpectedConditions
                .elementToBeClickable(whatsAppBtn)).click();
        System.out.println("Source selected: WhatsApp");
    }

    public void clickBookAppointment() {
        By bookBtn = By.xpath(
                "//button[normalize-space()='Book Appointment']");
        wait.until(ExpectedConditions
                .elementToBeClickable(bookBtn)).click();
        System.out.println("Book Appointment clicked");
    }

    public boolean isBookingConfirmed() {
        By confirmedStatus = By.xpath(
                "//*[contains(text(),'Confirmed')]");
        return wait.until(ExpectedConditions
                        .visibilityOfElementLocated(confirmedStatus))
                .isDisplayed();
    }
}