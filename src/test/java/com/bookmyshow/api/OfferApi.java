package com.bookmyshow.api;

public class OfferApi {

    public static Response applyOffer(String bookingId, String promo) {

        return given()
                .baseUri(ConfigReader.get("api.url"))
                .queryParam("promo", promo)
                .when()
                .post("/offers/apply/" + bookingId)
                .then()
                .extract().response();
    }
}
