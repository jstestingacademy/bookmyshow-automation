package com.bookmyshow.stepdefinitions;



import api.PaymentApi;
import base.BaseTest;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import pages.PaymentPage;

import static org.testng.Assert.assertEquals;

public class PaymentSteps extends BaseTest {

    PaymentPage paymentPage;

    @Given("user is on payment page")
    public void userOnPaymentPage() {
        paymentPage = new PaymentPage(getDriver());
        paymentPage.verifyPaymentPage();
    }

    // ✅ SUCCESS FLOW
    @When("user pays using {string}")
    public void payUsingMethod(String method) {

        paymentPage.selectPaymentMethod(method);
        paymentPage.clickPay();

        Response response =
                PaymentApi.makePayment(BookingSteps.bookingId);

        assertEquals(response.getStatusCode(), 200);
    }

    @Then("booking should be confirmed")
    public void verifyBookingConfirmed() {
        paymentPage.verifyConfirmation();
    }

    // ❌ FAILURE FLOW
    @When("payment fails")
    public void paymentFails() {

        Response response =
                PaymentApi.failPayment(BookingSteps.bookingId);

        assertEquals(response.getStatusCode(), 400);
    }

    @Then("seats should be released")
    public void verifySeatsReleased() {
        paymentPage.verifyFailureMessage();
    }
}
