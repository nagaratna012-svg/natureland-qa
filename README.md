# Natureland QA Automation Assessment
**Candidate:** Nagaratna  
**Email:** nagaratna012@gmail.com  
**Date:** June 2026

---

## Project Overview
End-to-end automation of Natureland Outlet booking
and checkout flow using Selenium Java with TestNG.

---

## Tech Stack
- Java 21
- Selenium 4.21.0
- TestNG 7.9.0
- WebDriverManager 5.8.0
- Maven 3.9.16
- Chrome Browser

---

## Project Structure
natureland-qa/

├── src/main/java/org/example/

│   ├── pages/

│   │   ├── LoginPage.java

│   │   ├── BookingPage.java

│   │   └── CheckoutPage.java

│   └── utils/

│       └── DriverManager.java

├── src/test/java/org/example/tests/

│   └── BookingFlowTest.java

├── testng.xml

└── pom.xml
---

## Setup Steps
1. Install Java JDK 21
2. Install Maven
3. Install IntelliJ IDEA
4. Install Google Chrome
5. Clone repository
6. Open in IntelliJ
7. Maven auto downloads dependencies

---

## How to Run Tests
1. Open BookingFlowTest.java
2. Right click → Run BookingFlowTest
3. Chrome opens automatically
4. Solve CAPTCHA manually (20 seconds)
5. Automation completes the rest

---

## Test Scenario Covered
1. Navigate to login page
2. Login with credentials
3. Open Calendar module
4. Create new booking for 2 Pax
5. Add 2 services for Pax 1
6. Add 1 service for Pax 2
7. Proceed to checkout
8. Partial payment via Cash
9. Remaining payment via VISA
10. Validate booking confirmed

---

## Framework Design
- Page Object Model (POM)
- Explicit waits (WebDriverWait)
- Reusable methods
- Test data separation
- Clean project structure

---

## BUG REPORT

| # | Bug Title | Steps | Expected | Actual | Severity |
|---|---|---|---|---|---|
| 1 | reCAPTCHA blocks automation | Open login page | No captcha in test env | reCAPTCHA appears | High |
| 2 | No Remember Me option | Go to login | Should have remember me | Not available | Low |
| 3 | Service prices without currency | Select service | Show SGD symbol | Shows only numbers | Medium |
| 4 | No validation on empty customer | Skip customer | Show error | Allows proceeding | High |
| 5 | Guest shown as GuestP1 | Add pax without name | Show Guest | Shows GuestP1 | Low |
| 6 | Therapist shown as code | View booking | Show full name | Shows DFFD kiam | Medium |
| 7 | No payment screen after booking | Book appointment | Go to payment | Goes to confirmed | High |
| 8 | No email confirmation | Complete booking | Send email | No email sent | Medium |
| 9 | Source has no default value | Open new booking | Default to Walk-in | Nothing selected | Low |
| 10 | GST not shown in checkout | View checkout | Show GST | Not displayed | Medium |
| 11 | Amount field is editable | View payment | Should be locked | Can change amount | High |
| 12 | Too many payment options | View payment | Categorized options | All mixed together | Low |
| 13 | Negative change due shown | Enter partial cash | Show remaining balance | Shows -$87.85 | Medium |
| 14 | Amount defaults to 0 | Open cash payment | Default to total due | Shows 0.00 | Low |
| 15 | MBS Casino payment option | View payments | Clear options only | Confusing option | Low |
| 16 | Amount due shows wrong value | View payment | $167.86 | Shows $167.85 | Medium |

---

## IMPROVEMENT SUGGESTIONS

1. **Remove reCAPTCHA in test environment**
   Add test mode that bypasses captcha for automation

2. **Add currency symbol to prices**
   Show SGD 77 instead of just 77 for clarity

3. **Add payment step before confirmation**
   Current flow skips payment before confirming booking

4. **Show therapist full names**
   Replace codes like DFFD with actual therapist names

5. **Send automated confirmation**
   Email or SMS confirmation to customer after booking

6. **Fix negative change due display**
   Show Remaining Balance instead of negative Change Due

7. **Add search for bookings**
   Allow searching bookings by customer name or
   appointment number

---

## TEST SUMMARY REPORT

| Item | Details |
|---|---|
| Tester | Nagaratna |
| Date | June 2026 |
| Environment | dev.outlet.natureland.hipster-virtual.com |
| Browser | Google Chrome Latest |
| Framework | Selenium Java + TestNG |

### Manual Testing
| Module | Total | Pass | Fail |
|---|---|---|---|
| Login | 3 | 2 | 1 |
| Calendar | 2 | 2 | 0 |
| Booking | 4 | 3 | 1 |
| Services | 3 | 3 | 0 |
| Payment | 3 | 2 | 1 |
| **Total** | **15** | **12** | **3** |

### Automation Testing
| Item | Details |
|---|---|
| Framework | Selenium Java + TestNG + POM |
| Scripts | 1 End-to-End test |
| Status | Partial (blocked by reCAPTCHA) |
| Coverage | Login, Booking, Services, Payment |

### Bugs Summary
| Severity | Count |
|---|---|
| High | 4 |
| Medium | 6 |
| Low | 6 |
| **Total** | **16** |

### Overall Result
Application core booking flow works correctly.
Main issues are reCAPTCHA blocking automation,
missing payment integration, and UI polish items.