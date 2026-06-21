package org.example.tests;

import org.example.pages.BookingPage;
import org.example.pages.CheckoutPage;
import org.example.pages.LoginPage;
import org.example.utils.DriverManager;
import org.testng.Assert;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Test;

public class BookingFlowTest {

    private LoginPage loginPage;
    private BookingPage bookingPage;
    private CheckoutPage checkoutPage;

    private static final String APP_URL =
            "https://dev.outlet.natureland.hipster-virtual.com/login";
    private static final String USERNAME =
            "tan@natureland.com";
    private static final String PASSWORD =
            "Hello@123";
    private static final String CUSTOMER_NAME =
            "Sandy Yeo";
    private static final String SERVICE_NAME =
            "60 Mins Body Therapy";
    private static final String PARTIAL_CASH = "80";
    private static final String REMAINING_AMOUNT = "87.85";

    @BeforeClass
    public void setUp() {
        loginPage = new LoginPage();
        bookingPage = new BookingPage();
        checkoutPage = new CheckoutPage();
        System.out.println("Setup complete!");
    }

    @Test
    public void testCompleteBookingAndCheckoutFlow()
            throws InterruptedException {

        System.out.println("Step 1: Opening login page");
        loginPage.navigateTo(APP_URL);

        System.out.println("Step 2: Logging in");
        loginPage.login(USERNAME, PASSWORD);
        Thread.sleep(3000);

        System.out.println("Step 3: Calendar loaded");
        bookingPage.openCalendar();

        System.out.println("Step 4: Creating booking");
        bookingPage.clickEmptyTimeSlot();

        bookingPage.selectCustomer(CUSTOMER_NAME);
        bookingPage.selectSource();

        System.out.println("Step 5: Adding services");
        bookingPage.selectService(SERVICE_NAME);
        bookingPage.addAnotherService(SERVICE_NAME);
        bookingPage.addPax();
        bookingPage.selectServiceForPax2(SERVICE_NAME);

        System.out.println("Step 6: Booking appointment");
        bookingPage.clickBookAppointment();
        Thread.sleep(2000);

        boolean confirmed = bookingPage.isBookingConfirmed();
        Assert.assertTrue(confirmed,
                "Booking should be confirmed!");
        System.out.println("Booking confirmed: " + confirmed);

        System.out.println("Step 7: Processing payment");
        checkoutPage.clickCheckIn();
        Thread.sleep(1000);
        checkoutPage.clickCheckOut();
        Thread.sleep(1000);
        checkoutPage.goToPayments();
        Thread.sleep(1000);
        checkoutPage.makePartialCashPayment(PARTIAL_CASH);
        Thread.sleep(1000);
        checkoutPage.makeRemainingPaymentViaVisa(
                REMAINING_AMOUNT);
        Thread.sleep(1000);

        System.out.println("Step 8: Validating payment");
        boolean paid = checkoutPage.isPaymentCompleted();
        Assert.assertTrue(paid,
                "Payment should be completed!");
        System.out.println("TEST PASSED!");
    }

    @AfterClass
    public void tearDown() {
        DriverManager.quitDriver();
        System.out.println("Browser closed!");
    }
}