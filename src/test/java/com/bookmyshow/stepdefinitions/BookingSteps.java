package com.bookmyshow.stepdefinitions;



import com.bookmyshow.pages.HomePage;
import com.bookmyshow.pages.MoviePage;
import com.bookmyshow.pages.SeatSelectionPage;

import api.BookingApi;
import base.BaseTest;
import io.cucumber.java.en.*;
import io.restassured.response.Response;
import pages.*;
import utils.ConfigReader;

public class BookingSteps extends BaseTest {

    HomePage homePage;
    MoviePage moviePage;
    SeatSelectionPage seatPage;

    static String bookingId;
    static String showId = "SHOW123"; // normally fetched dynamically

    @Given("user opens BookMyShow application")
    public void openBookMyShow() {
        getDriver().get(ConfigReader.get("url"));
        homePage = new HomePage(getDriver());
    }

    @When("user selects city {string}")
    public void selectCity(String city) {
        homePage.selectCity(city);
    }

    @When("user selects movie {string}")
    public void selectMovie(String movie) {
        moviePage = new MoviePage(getDriver());
        moviePage.selectMovie(movie);
    }

    @When("user selects show {string}")
    public void selectShow(String show) {
        moviePage.selectShow(show);
    }

    // 🔥 API + UI HYBRID
    @When("user locks {int} seats using API")
    public void lockSeatsUsingApi(int seats) {
        Response response =
                BookingApi.lockSeats(showId, seats);

        bookingId = response.jsonPath().getString("bookingId");
    }

    @When("user selects seats from UI")
    public void selectSeatsFromUI() {
        seatPage = new SeatSelectionPage(getDriver());
        seatPage.selectSeats(2);
    }

    @Then("booking summary should be displayed")
    public void verifyBookingSummary() {
        seatPage.verifyBookingSummary();
    }
}
