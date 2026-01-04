package com.bookmyshow.stepdefinitions;



import api.OfferApi;
import base.BaseTest;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import pages.OffersPage;

import static org.testng.Assert.assertEquals;

public class OfferSteps extends BaseTest {

    OffersPage offersPage;

    @Given("user is on booking summary page")
    public void onBookingSummaryPage() {
        offersPage = new OffersPage(getDriver());
        offersPage.verifySummaryPage();
    }

    @When("user applies promo code {string}")
    public void applyPromoCode(String promo) {

        Response response =
                OfferApi.applyOffer(
                        BookingSteps.bookingId, promo);

        assertEquals(response.getStatusCode(), 200);

        offersPage.applyPromoFromUI(promo);
    }

    @Then("discount should be applied {string}")
    public void verifyDiscountStatus(String status) {

        if (status.equalsIgnoreCase("success")) {
            offersPage.verifyDiscountApplied();
        } else {
            offersPage.verifyPromoError();
        }
    }
}
